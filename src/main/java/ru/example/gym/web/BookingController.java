package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Booking;
import ru.example.gym.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")
public class BookingController extends AbstractCrudController<Booking> {
    public BookingController(BookingRepository repository) {
        super(repository, "Запись");
    }

    @Override
    protected void setId(Booking entity, Long id) {
        entity.setId(id);
    }
}
