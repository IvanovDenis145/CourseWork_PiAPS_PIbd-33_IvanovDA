import { useState } from 'react';
import { Modal, Button, Form, Alert } from 'react-bootstrap';
import { estimationApi } from '../services/api';

const EstimationModal = ({ show, onHide, providerId, onSuccess }) => {
    const [value, setValue] = useState(5);
    const [comment, setComment] = useState('');
    const [error, setError] = useState('');
    const [loading, setLoading] = useState(false);

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (value < 1 || value > 10) {
            setError('Оценка должна быть от 1 до 10');
            return;
        }
        if (!Number.isInteger(value)) {
            setError('Оценка должна быть целым числом от 1 до 10');
            return;
        }
        setLoading(true);
        setError('');
        try {
            await estimationApi.create({ value, providerId, comment });
            if (onSuccess) onSuccess();
            onHide();
        } catch (err) {
            setError(err.response?.data?.message || 'Ошибка сохранения оценки');
        } finally {
            setLoading(false);
        }
    };

    return (
        <Modal show={show} onHide={onHide} centered>
            <Modal.Header closeButton>
                <Modal.Title>Оценка поставщика</Modal.Title>
            </Modal.Header>
            <Form onSubmit={handleSubmit}>
                <Modal.Body>
                    {error && <Alert variant="danger">{error}</Alert>}
                    <Form.Group className="mb-3">
                        <Form.Label>Оценка (1–10)</Form.Label>
                        <Form.Control
                            type="number"
                            min="1"
                            max="10"
                            step="1"
                            value={value}
                            onChange={(e) => setValue(parseInt(e.target.value))}
                            required
                        />
                    </Form.Group>
                    <Form.Group className="mb-3">
                        <Form.Label>Комментарий (необязательно)</Form.Label>
                        <Form.Control
                            as="textarea"
                            rows={3}
                            value={comment}
                            onChange={(e) => setComment(e.target.value)}
                        />
                    </Form.Group>
                </Modal.Body>
                <Modal.Footer>
                    <Button variant="secondary" onClick={onHide}>Отмена</Button>
                    <Button variant="primary" type="submit" disabled={loading}>
                        {loading ? 'Сохранение...' : 'Сохранить оценку'}
                    </Button>
                </Modal.Footer>
            </Form>
        </Modal>
    );
};

export default EstimationModal;