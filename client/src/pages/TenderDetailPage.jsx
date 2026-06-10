import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Container, Row, Col, Form, Button, Alert, Spinner, Card, Badge } from 'react-bootstrap';
import { tenderApi, providerApi } from '../services/api';
import { productTypeTranslations } from '../utils/translations';


const TenderDetailPage = () => {
    const { id } = useParams();
    const navigate = useNavigate();
    const [tender, setTender] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');
    const [filterType, setFilterType] = useState('');
    const [minEst, setMinEst] = useState('');
    const [maxEst, setMaxEst] = useState('');
    const [sortOrder, setSortOrder] = useState('desc'); // 'desc' или 'asc'

    useEffect(() => {
        tenderApi.get(id).then(res => {
            setTender(res.data);
        }).catch(err => {
            setError('Не удалось загрузить тендер');
            console.error(err);
        }).finally(() => setLoading(false));
    }, [id]);

    // Фильтрация и сортировка поставщиков
    const getFilteredProviders = () => {
        if (!tender) return [];
        let providers = [...tender.providers];
        if (filterType) {
            providers = providers.filter(p => p.productType === filterType);
        }
        if (minEst) {
            providers = providers.filter(p => (p.averageEstimation || 0) >= parseFloat(minEst));
        }
        if (maxEst) {
            providers = providers.filter(p => (p.averageEstimation || 0) <= parseFloat(maxEst));
        }
        providers.sort((a,b) => {
            const aEst = a.averageEstimation || 0;
            const bEst = b.averageEstimation || 0;
            return sortOrder === 'desc' ? bEst - aEst : aEst - bEst;
        });
        return providers;
    };

    if (loading) return <div className="text-center mt-5"><Spinner animation="border" /></div>;
    if (error) return <Container className="mt-4"><Alert variant="danger">{error}</Alert></Container>;
    if (!tender) return null;

    return (
        <Container className="mt-4">
            <Button variant="link" className="mb-3" onClick={() => navigate('/tenders')}>&larr; К списку тендеров</Button>
            <h3>{tender.tenderName}</h3>
            <Card className="mb-4">
                <Card.Body>
                    <Card.Title>Средняя оценка тендера</Card.Title>
                    <h2><Badge bg={tender.finalEstimation >= 8 ? 'success' : tender.finalEstimation >= 5 ? 'warning' : 'danger'}>
                        {tender.finalEstimation?.toFixed(2) || '0.00'}
                    </Badge></h2>
                    <Card.Text>Всего поставщиков: {tender.providers.length}</Card.Text>
                </Card.Body>
            </Card>

            <h4>Поставщики тендера</h4>
            <Row className="mb-3 g-2 align-items-end">
                <Col md={3}>
                    <Form.Label>Тип поставщика</Form.Label>
                    <Form.Select value={filterType} onChange={e => setFilterType(e.target.value)}>
                        <option value="">Все</option>
                        {Object.entries(productTypeTranslations).map(([key, label]) => <option key={key} value={key}>{label}</option>)}
                    </Form.Select>
                </Col>
                <Col md={2}>
                    <Form.Label>Мин. оценка</Form.Label>
                    <Form.Control type="number" step="0.1" min="0" max="10" value={minEst} onChange={e => setMinEst(e.target.value)} />
                </Col>
                <Col md={2}>
                    <Form.Label>Макс. оценка</Form.Label>
                    <Form.Control type="number" step="0.1" min="0" max="10" value={maxEst} onChange={e => setMaxEst(e.target.value)} />
                </Col>
                <Col md={2}>
                    <Form.Label>Сортировка по оценке</Form.Label>
                    <Form.Select value={sortOrder} onChange={e => setSortOrder(e.target.value)}>
                        <option value="desc">По убыванию</option>
                        <option value="asc">По возрастанию</option>
                    </Form.Select>
                </Col>
                <Col md={3}>
                    <Button variant="secondary" onClick={() => { setFilterType(''); setMinEst(''); setMaxEst(''); setSortOrder('desc'); }}>Сбросить фильтры</Button>
                </Col>
            </Row>

            {getFilteredProviders().length === 0 ? (
                <Alert variant="info">Нет поставщиков, удовлетворяющих фильтрам.</Alert>
            ) : (
                <Row xs={1} md={2} lg={3} className="g-4">
                    {getFilteredProviders().map(provider => (
                        <Col key={provider.id}>
                            <Card className="h-100">
                                <Card.Body>
                                    <Card.Title>{provider.providerName}</Card.Title>
                                    <Card.Subtitle className="mb-2 text-muted">
                                        {productTypeTranslations[provider.productType] || provider.productType}
                                    </Card.Subtitle>
                                    <Card.Text>
                                        <Row><Col xs={6} className="text-muted">Оценка:</Col><Col xs={6}>{provider.averageEstimation?.toFixed(2) ?? '—'}</Col></Row>
                                        <Row><Col xs={6} className="text-muted">Дата участия:</Col><Col xs={6}>{provider.participationDate}</Col></Row>
                                    </Card.Text>
                                </Card.Body>
                            </Card>
                        </Col>
                    ))}
                </Row>
            )}
        </Container>
    );
};

export default TenderDetailPage;