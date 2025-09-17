package hcmute.edu.vn.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import hcmute.edu.vn.Entity.Video;

public interface VideoRepository extends JpaRepository<Video, Integer> {

    @Query(name = "Video.findAll")
    List<Video> findAllVideos();

    @Query(name = "Video.findByTitle")
    List<Video> findByTitle(String title);

    @Query(name = "Video.findByTitleLike")
    List<Video> findByTitleLike(String title);

    @Query(name = "Video.findByContentType")
    List<Video> findByContentType(String contentType);

    @Query(name = "Video.findByCategoryId")
    List<Video> findByCategoryId(int cateId);

    @Query(name = "Video.countByCategory")
    long countByCategoryId(int cateId);
}
