package com.project.fitness.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Activity {
    @Id // represents below id variable as primary key
    @GeneratedValue(strategy = GenerationType.UUID) // generate id automatically
    private String id;

    @ManyToOne(fetch = FetchType.LAZY) //Many activities belongs to one user
    //FetchType.LAZY = User data is loaded only when needed for performance improvement
    @JoinColumn(
            name = "user_id", // join "user" and "activity" table based on user_id column
            nullable = false, // Activity must belong to a user_id
            foreignKey = @ForeignKey(name = "fk_activity_user")
    )
    private User user;

    @Enumerated(EnumType.STRING)
    private ActivityType activityType;

    // stores data into json format to avoid creation of extra columns for every "additionalMetrics"
    // json format example
//    additionalMetrics{
//        "heartRate": 120,
//            "steps": 5000,
//            "speed": 6.5
//    }
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String, Object> additionalMetrics;

    private Integer duration;
    private Integer calloriesBurned;
    private LocalDateTime startTime;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(
            mappedBy = "activity",
            cascade = CascadeType.ALL,  //save/delete automatically
            orphanRemoval = true //remove recommendation from DB
    )
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<>();
}
