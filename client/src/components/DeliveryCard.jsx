import { useState } from 'react';
import { Card, Button, Badge, Row, Col, Form } from 'react-bootstrap';
import { deliveryApi } from '../services/api';
import api from '../services/api';
import { statusTranslations } from '../utils/translations';

const statusVariant = { Pending: 'secondary', OnTheWay: 'primary', Delivered: 'success', Delayed: 'danger', Cancelled: 'dark' };

const DeliveryCard = ({ delivery, onEdit, onDelete, onStatusChange }) => {
    const role = api.getRole();
    const canChangeStatus = role === 'ADMIN' || role === 'MANAGER';
    const [selectedStatus, setSelectedStatus] = useState(delivery.status);
    const [changing, setChanging] = useState(false);

    const handleStatusChange = async () => {
        if (selectedStatus === delivery.status) return;
        setChanging(true);
        try {
            await deliveryApi.changeStatus(delivery.id, selectedStatus);
            if (onStatusChange) onStatusChange();
        } catch (err) {
            alert('Не удалось изменить статус');
        } finally {
            setChanging(false);
        }
    };

    return (
        <Card className="h-100 shadow-sm">
            <Card.Body>
                <Card.Title className="d-flex justify-content-between align-items-start">
                    <span>{delivery.deliveryName}</span>
                    {!canChangeStatus && <Badge bg={statusVariant[delivery.status]}>{statusTranslations[delivery.status] || delivery.status}</Badge>}
                </Card.Title>
                {canChangeStatus && (
                    <div className="mb-2">
                        <Form.Select size="sm" value={selectedStatus} onChange={e => setSelectedStatus(e.target.value)} disabled={changing}>
                            <option value="Pending">Ожидает отправки</option>
                            <option value="OnTheWay">В пути</option>
                            <option value="Delivered">Доставлен</option>
                            <option value="Delayed">Задержан</option>
                            <option value="Cancelled">Отменён</option>
                        </Form.Select>
                        {selectedStatus !== delivery.status && (
                            <Button size="sm" variant="outline-primary" className="mt-1" onClick={handleStatusChange} disabled={changing}>
                                {changing ? 'Сохранение...' : 'Применить'}
                            </Button>
                        )}
                    </div>
                )}
                <Card.Subtitle className="mb-2 text-muted">Заказ: {delivery.orderName || delivery.orderId}</Card.Subtitle>
                <div className="card-text">
                    <Row><Col xs={6} className="text-muted">Кол-во:</Col><Col xs={6}>{delivery.productsQuantity}</Col></Row>
                    <Row><Col xs={6} className="text-muted">Сумма:</Col><Col xs={6}>{delivery.allPrice} ₽</Col></Row>
                    <Row><Col xs={6} className="text-muted">Дата отправки:</Col><Col xs={6}>{delivery.date}</Col></Row>
                    <Row><Col xs={6} className="text-muted">Ожидаемая дата:</Col><Col xs={6}>{delivery.deliveryTime}</Col></Row>
                </div>
                <div className="d-flex justify-content-end gap-2 mt-3">
                    <Button size="sm" variant="outline-primary" onClick={() => onEdit(delivery.id)}>Ред.</Button>
                    <Button size="sm" variant="outline-danger" onClick={() => onDelete(delivery.id)}>Удалить</Button>
                </div>
            </Card.Body>
        </Card>
    );
};

export default DeliveryCard;