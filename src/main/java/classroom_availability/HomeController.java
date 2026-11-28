
package classroom_availability;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    // Home Page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message",
                "Welcome to Classroom Availability System!");
        return "home";
    }

    // View All Classrooms
    @GetMapping("/classrooms")
    public String classrooms(Model model) {

        List<Map<String, String>> classroomList = List.of(
            Map.of("name", "Room A101",
                   "building", "Block A",
                   "capacity", "60 Students",
                   "status", "Available"),

            Map.of("name", "Room A102",
                   "building", "Block A",
                   "capacity", "40 Students",
                   "status", "Occupied"),

            Map.of("name", "Room B201",
                   "building", "Block B",
                   "capacity", "80 Students",
                   "status", "Available"),

            Map.of("name", "Room C301",
                   "building", "Block C",
                   "capacity", "50 Students",
                   "status", "Occupied")
        );

        model.addAttribute("classrooms", classroomList);
        return "classrooms";
    }

    // Check Availability Page
    @GetMapping("/check-availability")
    public String checkAvailability(Model model) {

        List<Map<String, String>> classroomList = List.of(
            Map.of("name", "Room A101",
                   "building", "Block A",
                   "capacity", "60 Students",
                   "status", "Available"),

            Map.of("name", "Room A102",
                   "building", "Block A",
                   "capacity", "40 Students",
                   "status", "Occupied"),

            Map.of("name", "Room B201",
                   "building", "Block B",
                   "capacity", "80 Students",
                   "status", "Available"),

            Map.of("name", "Room C301",
                   "building", "Block C",
                   "capacity", "50 Students",
                   "status", "Occupied")
        );

        model.addAttribute("classrooms", classroomList);
        return "check-availability";
    }

    // Display Booking Form
    @GetMapping("/booking")
    public String booking() {
        return "booking";
    }

    // Submit Classroom Booking
    @PostMapping("/booking")
    public String submitBooking(
            @RequestParam String facultyName,
            @RequestParam String classroom,
            @RequestParam String bookingDate,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam String purpose,
            RedirectAttributes redirectAttributes) {

        // Validate booking time
        if (startTime.compareTo(endTime) >= 0) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "End time must be after start time."
            );
            return "redirect:/booking";
        }

        // Create and store booking
        Booking booking = new Booking(
                facultyName,
                classroom,
                bookingDate,
                startTime,
                endTime,
                purpose
        );

        BookingStorage.bookings.add(booking);

        redirectAttributes.addFlashAttribute(
                "success",
                "Your classroom booking was submitted successfully!"
        );

        return "redirect:/bookings";
    }

    // View Booking Status
    @GetMapping("/bookings")
    public String viewBookings(Model model) {
        model.addAttribute("bookings", BookingStorage.bookings);
        return "bookings";
    }

    // Admin Page
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("bookings", BookingStorage.bookings);
        return "admin";
    }

    // Approve Booking
    @PostMapping("/admin/approve/{index}")
    public String approve(@PathVariable int index) {

        if (index >= 0 && index < BookingStorage.bookings.size()) {
            BookingStorage.bookings.get(index).setStatus("Approved");
        }

        return "redirect:/admin";
    }

    // Reject Booking
    @PostMapping("/admin/reject/{index}")
    public String reject(@PathVariable int index) {

        if (index >= 0 && index < BookingStorage.bookings.size()) {
            BookingStorage.bookings.get(index).setStatus("Rejected");
        }

        return "redirect:/admin";
    }
}
