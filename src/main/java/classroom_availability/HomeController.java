package classroom_availability;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    // Home page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Display booking form
    @GetMapping("/booking")
    public String booking() {
        return "booking";
    }

    // Submit booking
    @PostMapping("/booking")
    public String submitBooking(
            @RequestParam String facultyName,
            @RequestParam String classroom,
            @RequestParam String bookingDate,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam String purpose) {

        if (facultyName.isBlank() ||
            classroom.isBlank() ||
            bookingDate.isBlank() ||
            startTime.isBlank() ||
            endTime.isBlank() ||
            purpose.isBlank()) {

            return "redirect:/booking";
        }

        Booking newBooking = new Booking(
                facultyName,
                classroom,
                bookingDate,
                startTime,
                endTime,
                purpose
        );

        BookingStorage.bookings.add(newBooking);

        // IMPORTANT: Redirect to booking status page
        return "redirect:/bookings";
    }

    // Display booking status
    @GetMapping("/bookings")
    public String bookingStatus(Model model) {

        model.addAttribute(
                "bookings",
                BookingStorage.bookings
        );

        return "bookings";
    }

    // Admin dashboard
    @GetMapping("/admin")
    public String admin(Model model) {

        model.addAttribute(
                "bookings",
                BookingStorage.bookings
        );

        return "admin";
    }

    // Approve booking
    @GetMapping("/admin/approve/{index}")
    public String approveBooking(@PathVariable int index) {

        if (index >= 0 &&
            index < BookingStorage.bookings.size()) {

            BookingStorage.bookings
                    .get(index)
                    .setStatus("Approved");
        }

        return "redirect:/admin";
    }

    // Reject booking
    @GetMapping("/admin/reject/{index}")
    public String rejectBooking(@PathVariable int index) {

        if (index >= 0 &&
            index < BookingStorage.bookings.size()) {

            BookingStorage.bookings
                    .get(index)
                    .setStatus("Rejected");
        }

        return "redirect:/admin";
    }
}