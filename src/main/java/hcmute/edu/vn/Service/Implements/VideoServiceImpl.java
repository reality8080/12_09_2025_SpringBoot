package hcmute.edu.vn.Service.Implements;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hcmute.edu.vn.Entity.Category;
import hcmute.edu.vn.Entity.Video;
import hcmute.edu.vn.Repository.CategoryRepository;
import hcmute.edu.vn.Repository.VideoRepository;
import hcmute.edu.vn.Service.VideoService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Video> getAllVideos(int userId, int roleId) {
        if (roleId == 1 || roleId == 3) { // Admin
            return videoRepository.findAllVideos();
        } else { // Manager or User
            return videoRepository.findAllVideos().stream()
                    .filter(v -> v.getCategory().getUser().getId() == userId)
                    .toList();
        }
    }

    @Override
    public Optional<Video> getVideoById(int videoId, int userId, int roleId) {
        Optional<Video> video = videoRepository.findById(videoId);
        if (video.isPresent()) {
            if (roleId == 1 || video.get().getCategory().getUser().getId() == userId) {
                return video;
            }
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Video createVideo(Video video, int userId, int roleId) {
        Optional<Category> category = categoryRepository.findById(video.getCategory().getCateid());
        if (category.isPresent()) {
            if (roleId == 1 || category.get().getUser().getId() == userId) {
                return videoRepository.save(video);
            }
            throw new RuntimeException("Unauthorized to create video in this category");
        }
        throw new RuntimeException("Category not found");
    }

    @Override
    @Transactional
    public Video updateVideo(int videoId, Video updatedVideo, int userId, int roleId) {
        Optional<Video> existingVideo = videoRepository.findById(videoId);
        if (existingVideo.isPresent()) {
            if (roleId == 1 || existingVideo.get().getCategory().getUser().getId() == userId) {
                entityManager.createNamedQuery("Video.updateTitleById")
                        .setParameter("title", updatedVideo.getTitle())
                        .setParameter("videoId", videoId)
                        .executeUpdate();
                existingVideo.get().setTitle(updatedVideo.getTitle());
                existingVideo.get().setFilePath(updatedVideo.getFilePath());
                existingVideo.get().setContentType(updatedVideo.getContentType());
                Optional<Category> category = categoryRepository.findById(updatedVideo.getCategory().getCateid());
                if (category.isPresent() && (roleId == 1 || category.get().getUser().getId() == userId)) {
                    existingVideo.get().setCategory(category.get());
                } else {
                    throw new RuntimeException("Unauthorized to change category");
                }
                return videoRepository.save(existingVideo.get());
            }
            throw new RuntimeException("Unauthorized to update this video");
        }
        throw new RuntimeException("Video not found");
    }

    @Override
    @Transactional
    public void deleteVideo(int videoId, int userId, int roleId) {
        Optional<Video> video = videoRepository.findById(videoId);
        if (video.isPresent()) {
            if (roleId == 1 || video.get().getCategory().getUser().getId() == userId) {
                entityManager.createNamedQuery("Video.deleteById")
                        .setParameter("videoId", videoId)
                        .executeUpdate();
            } else {
                throw new RuntimeException("Unauthorized to delete this video");
            }
        } else {
            throw new RuntimeException("Video not found");
        }
    }

    @Override
    public List<Video> findByTitle(String title, int userId, int roleId) {
        if (roleId == 1) {
            return videoRepository.findByTitleLike("%" + title + "%");
        } else {
            return videoRepository.findAllVideos().stream()
                    .filter(v -> v.getCategory().getUser().getId() == userId && v.getTitle().contains(title))
                    .toList();
        }
    }

    @Override
    public long countVideosByCategory(int cateId, int userId, int roleId) {
        Optional<Category> category = categoryRepository.findById(cateId);
        if (category.isPresent()) {
            if (roleId == 1 || category.get().getUser().getId() == userId) {
                return videoRepository.countByCategoryId(cateId);
            }
            throw new RuntimeException("Unauthorized to access this category");
        }
        throw new RuntimeException("Category not found");
    }
}