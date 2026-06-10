import { Card, Button, Badge, Row, Col } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';

const TenderCard = ({ tender, onEdit, onDelete }) => {
    const navigate = useNavigate();
    const estimationColor = tender.finalEstimation >= 8 ? 'success' : tender.finalEstimation >= 5 ? 'warning' : 'secondary';
    return (
        <Card className="h-100 shadow-sm">
            <Card.Body>
                <Card.Title>{tender.tenderName}</Card.Title>
                <Card.Text>
                    <Row><Col xs={6} className="text-muted">Средняя оценка:</Col>
                        <Col xs={6}><Badge bg={estimationColor}>{tender.finalEstimation?.toFixed(2) ?? '—'}</Badge></Col>
                    </Row>
                    <Row><Col xs={6} className="text-muted">Поставщиков:</Col><Col xs={6}>{tender.providers?.length || 0}</Col></Row>
                </Card.Text>
                <div className="d-flex justify-content-end gap-2 mt-3">
                    <Button variant="outline-primary" size="sm" onClick={() => navigate(`/tenders/${tender.id}`)}>Подробнее</Button>
                    <Button variant="outline-primary" size="sm" onClick={() => onEdit(tender.id)}>Ред.</Button>
                    <Button variant="outline-danger" size="sm" onClick={() => onDelete(tender.id)}>Удалить</Button>
                </div>
            </Card.Body>
        </Card>
    );
};

export default TenderCard;