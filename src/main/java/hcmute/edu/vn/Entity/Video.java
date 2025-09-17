package hcmute.edu.vn.Entity;

import java.io.Serializable;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;



@Entity
@Table(name = "Videos")
@NamedQueries({
    // Lấy tất cả video
    @NamedQuery(name = "Video.findAll", query = "SELECT v FROM Video v"),

    // Tìm video theo tiêu đề chính xác
    @NamedQuery(name = "Video.findByTitle", query = "SELECT v FROM Video v WHERE v.title = :title"),

    // Tìm video theo tiêu đề gần đúng (LIKE)
    @NamedQuery(name = "Video.findByTitleLike", query = "SELECT v FROM Video v WHERE v.title LIKE :title"),

    // Tìm video theo loại nội dung (contentType)
    @NamedQuery(name = "Video.findByContentType", query = "SELECT v FROM Video v WHERE v.contentType = :contentType"),

    // Tìm video theo danh mục (category)
    @NamedQuery(name = "Video.findByCategoryId", query = "SELECT v FROM Video v WHERE v.category.cateid = :cateId"),

    // Đếm số video theo danh mục
    @NamedQuery(name = "Video.countByCategory", query = "SELECT COUNT(v) FROM Video v WHERE v.category.cateid = :cateId"),

    // Xóa video theo ID
    @NamedQuery(name = "Video.deleteById", query = "DELETE FROM Video v WHERE v.videoId = :videoId"),

    // Cập nhật tiêu đề video theo ID
    @NamedQuery(name = "Video.updateTitleById", query = "UPDATE Video v SET v.title = :title WHERE v.videoId = :videoId")
})
public class Video implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Video() {
		super();
	}

	public int getVideoId() {
		return videoId;
	}

	public void setVideoId(int videoId) {
		this.videoId = videoId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Video(int videoId, String title, String filePath, String contentType, Category category) {
		super();
		this.videoId = videoId;
		this.title = title;
		this.filePath = filePath;
		this.contentType = contentType;
		this.category = category;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int videoId;

	@Column(name = "title", nullable = false)
	private String title;

	@Column(name = "file_path")
	private String filePath;

	@Column(name = "content_type")
	private String contentType;

	@ManyToOne
	@JoinColumn(name = "cateId", referencedColumnName = "cateid")
	private Category category;

}
