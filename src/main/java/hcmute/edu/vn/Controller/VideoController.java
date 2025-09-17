package hcmute.edu.vn.Controller;

import hcmute.edu.vn.Entity.Video;
import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Service.VideoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class VideoController {

    @Autowired
    private VideoService videoService;

    // List videos
    @GetMapping("/{role}/videos")
    public String listVideos(@PathVariable String role, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        List<Video> videos = videoService.getAllVideos(user.getId(), user.getRoleid());
        model.addAttribute("videos", videos);
        return role + "-videos";
    }

    // View video
    @GetMapping("/{role}/videos/{id}")
    public String viewVideo(@PathVariable String role, @PathVariable int id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        Optional<Video> video = videoService.getVideoById(id, user.getId(), user.getRoleid());
        if (video.isPresent()) {
            model.addAttribute("video", video.get());
            return role + "-video-view";
        }
        return "redirect:/" + role + "/home";
    }

    // Create video form
    @GetMapping("/{role}/videos/create")
    public String createVideoForm(@PathVariable String role, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        model.addAttribute("video", new Video());
        return role + "-video-form";
    }

    // Create video
    @PostMapping("/{role}/videos/create")
    public String createVideo(@PathVariable String role, @ModelAttribute Video video, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        videoService.createVideo(video, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Update video form
    @GetMapping("/{role}/videos/update/{id}")
    public String updateVideoForm(@PathVariable String role, @PathVariable int id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        Optional<Video> video = videoService.getVideoById(id, user.getId(), user.getRoleid());
        if (video.isPresent()) {
            model.addAttribute("video", video.get());
            return role + "-video-form";
        }
        return "redirect:/" + role + "/home";
    }

    // Update video
    @PostMapping("/{role}/videos/update/{id}")
    public String updateVideo(@PathVariable String role, @PathVariable int id, @ModelAttribute Video video, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        videoService.updateVideo(id, video, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Delete video
    @GetMapping("/{role}/videos/delete/{id}")
    public String deleteVideo(@PathVariable String role, @PathVariable int id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !roleMatches(user.getRoleid(), role)) return "redirect:/login";
        videoService.deleteVideo(id, user.getId(), user.getRoleid());
        return "redirect:/" + role + "/home";
    }

    // Helper to match role string to id
    private boolean roleMatches(int roleId, String role) {
        return (roleId == 1 && "user".equals(role)) ||
               (roleId == 2 && "manager".equals(role)) ||
               (roleId == 3 && "admin".equals(role));
    }
}