import { Card, Button, Row, Col } from 'react-bootstrap';

const OrderCard = ({ order, onEdit, onDelete }) => {
    return (
        <Card className="h-100 shadow-sm">
            <Card.Body>
                <Card.Title>{order.orderName}</Card.Title>
                <Card.Subtitle className="mb-2 text-muted">
                    План: {order.purchasePlanName || order.purchasePlanId}
                </Card.Subtitle>
                <Card.Text>
                    <Row className="mt-2">
                        <Col xs={6} className="text-muted">Дата:</Col>
                        <Col xs={6}>{order.date}</Col>
                    </Row>
                    <Row>
                        <Col xs={6} className="text-muted">Количество:</Col>
                        <Col xs={6}>{order.productsQuantity}</Col>
                    </Row>
                    <Row>
                        <Col xs={6} className="text-muted">Сумма:</Col>
                        <Col xs={6}>{order.allPrice?.toFixed(2)} ₽</Col>
                    </Row>
                </Card.Text>
                <div className="d-flex justify-content-end gap-2 mt-3">
                    <Button variant="outline-primary" size="sm" onClick={() => onEdit(order.id)}>Редактировать</Button>
                    <Button variant="outline-danger" size="sm" onClick={() => onDelete(order.id)}>Удалить</Button>
                </div>
            </Card.Body>
        </Card>
    );
};

export default OrderCard;