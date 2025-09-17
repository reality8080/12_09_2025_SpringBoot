package hcmute.edu.vn.Service;

import java.util.List;
import java.util.Optional;

import hcmute.edu.vn.Entity.Video;

public interface VideoService {

    List<Video> getAllVideos(int userId, int roleId);

    Optional<Video> getVideoById(int videoId, int userId, int roleId);

    Video createVideo(Video video, int userId, int roleId);

    Video updateVideo(int videoId, Video updatedVideo, int userId, int roleId);

    void deleteVideo(int videoId, int userId, int roleId);

    List<Video> findByTitle(String title, int userId, int roleId);

    long countVideosByCategory(int cateId, int userId, int roleId);
}