import { useState } from 'react';
import { Card, Button, Badge, Row, Col, Form, Modal, Alert } from 'react-bootstrap';
import {invalidateCache, purchasePlanApi} from '../services/api';
import api from '../services/api';
import { statusTranslations } from '../utils/translations';

const statusVariant = { UnderApproval: 'warning', Agreed: 'success', Rejected: 'danger' };

const PurchasePlanCard = ({ plan, onEdit, onDelete, onStatusChange }) => {
    const role = api.getRole();
    const canChangeStatus = role === 'ADMIN' || role === 'DIRECTOR';
    const [showModal, setShowModal] = useState(false);
    const [selectedStatus, setSelectedStatus] = useState(plan.status);
    const [comment, setComment] = useState('');
    const [changing, setChanging] = useState(false);
    const [error, setError] = useState('');

    const openStatusModal = () => {
        setSelectedStatus(plan.status);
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
            await purchasePlanApi.changeStatus(plan.id, selectedStatus, comment);
            invalidateCache('/purchase-plan');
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
                    <Card.Title className="d-flex justify-content-between align-items-start">
                        <span>{plan.planName}</span>
                    </Card.Title>
                    <div className="mb-2 d-flex align-items-center gap-2">
                        <Badge bg={statusVariant[plan.status]}>
                            {statusTranslations[plan.status] || plan.status}
                        </Badge>
                        {canChangeStatus && (
                            <Button variant="outline-info" size="sm" onClick={openStatusModal}>
                                Изменить статус
                            </Button>
                        )}
                    </div>
                    {plan.comments && (
                        <div className="small text-muted mt-1">
                            <i className="bi bi-chat"></i> {plan.comments}
                        </div>
                    )}
                    <Card.Subtitle className="mb-2 text-muted">Поставщик: {plan.providerName}</Card.Subtitle>
                    <Card.Text>
                        <Row><Col xs={6} className="text-muted">Дата:</Col><Col xs={6}>{plan.date}</Col></Row>
                        <Row><Col xs={6} className="text-muted">Стоимость:</Col><Col xs={6}>{plan.price?.toFixed(2)} ₽</Col></Row>
                    </Card.Text>
                    <div className="d-flex justify-content-end gap-2 mt-3">
                        {(role === 'ADMIN' || role === 'MANAGER') && (
                            <>
                                <Button variant="outline-primary" size="sm" onClick={() => onEdit(plan.id)}>Ред.</Button>
                                <Button variant="outline-danger" size="sm" onClick={() => onDelete(plan.id)}>Удалить</Button>
                            </>
                        )}
                    </div>
                </Card.Body>
            </Card>

            <Modal show={showModal} onHide={() => setShowModal(false)} centered>
                <Modal.Header closeButton><Modal.Title>Изменить статус плана</Modal.Title></Modal.Header>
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

export default PurchasePlanCard;