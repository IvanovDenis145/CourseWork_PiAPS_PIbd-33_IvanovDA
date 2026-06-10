import { Card, Button, Row, Col, Badge } from 'react-bootstrap';
import { useState } from 'react';
import EstimationModal from './EstimationModal';
import { productTypeTranslations } from '../utils/translations';

const ProviderCard = ({ provider, onEdit, onDelete, onEstimationSuccess }) => {
    const [showEstimationModal, setShowEstimationModal] = useState(false);

    const getEstimationColor = (est) => {
        if (!est) return 'secondary';
        if (est >= 8) return 'success';
        if (est >= 5) return 'warning';
        return 'danger';
    };

    return (
        <>
            <Card className="h-100 shadow-sm">
                <Card.Body>
                    <Card.Title className="d-flex justify-content-between align-items-start">
                        <span>{provider.providerName}</span>
                        <Badge bg={getEstimationColor(provider.averageEstimation)}>
                            {provider.averageEstimation?.toFixed(1) ?? 'Нет оценок'}
                        </Badge>
                    </Card.Title>
                    <Card.Subtitle className="mb-2 text-muted">
                        {productTypeTranslations[provider.productType] || provider.productType}
                    </Card.Subtitle>
                    <div className="d-flex justify-content-end gap-2 mt-3 flex-wrap">
                        <Button variant="outline-primary" size="sm" onClick={() => onEdit(provider.id)}>
                            <i className="bi bi-pencil"></i> Редактировать
                        </Button>
                        <Button variant="outline-info" size="sm" onClick={() => setShowEstimationModal(true)}>
                            <i className="bi bi-star"></i> Оценить
                        </Button>
                        <Button variant="outline-danger" size="sm" onClick={() => onDelete(provider.id)}>
                            <i className="bi bi-trash"></i> Удалить
                        </Button>
                    </div>
                </Card.Body>
            </Card>

            <EstimationModal
                show={showEstimationModal}
                onHide={() => setShowEstimationModal(false)}
                providerId={provider.id}
                onSuccess={onEstimationSuccess}
            />
        </>
    );
};

export default ProviderCard;