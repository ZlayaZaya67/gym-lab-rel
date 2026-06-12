package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Payment;
import ru.example.gym.repository.PaymentRepository;

@RestController
@RequestMapping("/api/payments")
public class PaymentController extends AbstractCrudController<Payment> {
    public PaymentController(PaymentRepository repository) {
        super(repository, "Платеж");
    }

    @Override
    protected void setId(Payment entity, Long id) {
        entity.setId(id);
    }
}
