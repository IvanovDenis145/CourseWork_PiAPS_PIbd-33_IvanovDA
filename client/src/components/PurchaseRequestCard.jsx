import { useState } from 'react';
import { Card, Button, Badge, Row, Col, Form, Modal, Alert } from 'react-bootstrap';
import { purchaseRequestApi, invalidateCache } from '../services/api';
import api from '../services/api';
import { statusTranslations, productTypeTranslations } from '../utils/translations';

const statusVariant = { UnderApproval: 'warning', Agreed: 'success', Rejected: 'danger' };

const PurchaseRequestCard = ({ request, onEdit, onDelete, onStatusChange }) => {
    const role = api.getRole();
    const canChangeStatus = role === 'ADMIN' || role === 'DIRECTOR';
    const [showModal, setShowModal] = useState(false);
    const [selectedStatus, setSelectedStatus] = useState(request.status);
    const [comment, setComment] = useState('');
    const [changing, setChanging] = useState(false);
    const [error, setError] = useState('');

    const openStatusModal = () => {
        setSelectedStatus(request.status);
        setComment('');
        setError('');
        setShowModal(true);
    };

    const handleStatusChange = async () => {
        if (!comment.trim()) {
            setError('Пожалуйста, укажите причину изменения статуса');
            return;
        }
        setChanging(true);
        try {
            await purchaseRequestApi.changeStatus(request.id, selectedStatus, comment);
            invalidateCache('/purchase-request');
            if (onStatusChange) onStatusChange();
            setShowModal(false);
        } catch (err) {
            setError(err.response?.data?.message || 'Ошибка изменения статуса');
        } finally {
            setChanging(false);
        }
    };

    return (
        <>
            <Card className="h-100 shadow-sm">
                <Card.Body>
                    <Card.Title>{request.productName}</Card.Title>
                    <Card.Subtitle className="mb-2 text-muted">
                        {productTypeTranslations[request.productType] || request.productType}
                    </Card.Subtitle>
                    <div className="mb-2 d-flex align-items-center gap-2">
                        <Badge bg={statusVariant[request.status]}>
                            {statusTranslations[request.status] || request.status}
                        </Badge>
                        {canChangeStatus && (
                            <Button variant="outline-info" size="sm" onClick={openStatusModal}>
                                Изменить статус
                            </Button>
                        )}
                    </div>
                    {request.comments && (
                        <div className="small text-muted mt-1">
                            <i className="bi bi-chat"></i> {request.comments}
                        </div>
                    )}
                    <Card.Text className="mt-2">
                        <Row><Col xs={6} className="text-muted">Цена:</Col><Col xs={6}>{request.price} ₽</Col></Row>
                        <Row><Col xs={6} className="text-muted">Подразделение:</Col><Col xs={6}>{request.divisionName}</Col></Row>
                    </Card.Text>
                    <div className="d-flex justify-content-end gap-2 mt-3">
                        {(role === 'ADMIN' || role === 'MANAGER') && (
                            <>
                                <Button variant="outline-primary" size="sm" onClick={() => onEdit(request.id)}>Ред.</Button>
                                <Button variant="outline-danger" size="sm" onClick={() => onDelete(request.id)}>Удалить</Button>
                            </>
                        )}
                    </div>
                </Card.Body>
            </Card>

            <Modal show={showModal} onHide={() => setShowModal(false)} centered>
                <Modal.Header closeButton><Modal.Title>Изменить статус заявки</Modal.Title></Modal.Header>
                <Modal.Body>
                    {error && <Alert variant="danger">{error}</Alert>}
                    <Form.Group className="mb-3">
                        <Form.Label>Новый статус</Form.Label>
                        <Form.Select value={selectedStatus} onChange={e => setSelectedStatus(e.target.value)}>
                            <option value="UnderApproval">На рассмотрении</option>
                            <option value="Agreed">Согласован</option>
                            <option value="Rejected">Отклонён</option>
                        </Form.Select>
                    </Form.Group>
                    <Form.Group className="mb-3">
                        <Form.Label>Комментарий (причина изменения)</Form.Label>
                        <Form.Control as="textarea" rows={3} value={comment} onChange={e => setComment(e.target.value)} placeholder="Укажите причину..." required />
                    </Form.Group>
                </Modal.Body>
                <Modal.Footer>
                    <Button variant="secondary" onClick={() => setShowModal(false)}>Отмена</Button>
                    <Button variant="primary" onClick={handleStatusChange} disabled={changing}>
                        {changing ? 'Сохранение...' : 'Применить'}
                    </Button>
                </Modal.Footer>
            </Modal>
        </>
    );
};

export default PurchaseRequestCard;