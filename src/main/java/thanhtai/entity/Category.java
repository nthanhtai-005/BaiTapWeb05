package thanhtai.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Category")
public class Category {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String categoryname;
	private String description;
	private String image;

	@ManyToOne
	@JoinColumn(name = "userid") // phải khớp tên cột trong DB
	private User user;
	// getters / setters
}
