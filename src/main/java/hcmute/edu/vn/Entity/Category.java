package hcmute.edu.vn.Entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
@SuppressWarnings("serial")
@Entity
@Table(name = "Categories")
@NamedQueries({
    // Lấy tất cả các Category
    @NamedQuery(name = "Category.findAll", query = "SELECT c FROM Category c"),

    // Tìm kiếm Category theo tên (tìm kiếm một phần)
    @NamedQuery(name = "Category.findByCategoryName", query = "SELECT c FROM Category c WHERE c.catename LIKE :catename"),

    // Tìm Category theo userId
    @NamedQuery(name = "Category.findByCategoryUser", query = "SELECT c FROM Category c WHERE c.user.id = :userId"),

    // Tìm Category theo tên chính xác
    @NamedQuery(name = "Category.findByExactName", query = "SELECT c FROM Category c WHERE c.catename = :catename"),

    // Tìm Category có hình ảnh không rỗng
    @NamedQuery(name = "Category.findWithImages", query = "SELECT c FROM Category c WHERE c.images IS NOT NULL AND c.images <> ''"),

    // Đếm số lượng Category của một user
    @NamedQuery(name = "Category.countByUser", query = "SELECT COUNT(c) FROM Category c WHERE c.user.id = :userId"),

    // Xóa Category theo ID (chỉ dùng được với executeUpdate)
    @NamedQuery(name = "Category.deleteById", query = "DELETE FROM Category c WHERE c.cateid = :cateid"),

    // Cập nhật tên Category theo ID (chỉ dùng được với executeUpdate)
    @NamedQuery(name = "Category.updateNameById", query = "UPDATE Category c SET c.catename = :catename WHERE c.cateid = :cateid")
})

public class Category implements Serializable {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cateid;
	
	public Category() {
		super();
	}

	public Category(int cateid, String catename, String images, User user, List<Video> videos) {
		super();
		this.cateid = cateid;
		this.catename = catename;
		this.images = images;
		this.user = user;
		this.videos = videos;
	}

	public int getCateid() {
		return cateid;
	}

	public void setCateid(int cateid) {
		this.cateid = cateid;
	}

	public String getCatename() {
		return catename;
	}

	public void setCatename(String catename) {
		this.catename = catename;
	}

	public String getImages() {
		return images;
	}

	public void setImages(String images) {
		this.images = images;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Video> getVideos() {
		return videos;
	}

	public void setVideos(List<Video> videos) {
		this.videos = videos;
	}

	@Column(name = "categoryName", columnDefinition = "NVARCHAR(255)")
	private String catename;
	
	@Column(columnDefinition = "NVARCHAR(255)")
	private String images;
	
	@ManyToOne
	@JoinColumn(name = "userId", referencedColumnName = "id")
	private User user;
	
	@OneToMany(mappedBy = "category")
	private List<Video> videos;
}
