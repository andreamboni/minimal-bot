package com.minimal_not_a_bot.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
@Entity
@Table(name="blog-post", uniqueConstraints=@UniqueConstraint(columnNames={"url"}))
public class BlogPost {
    @Id 
    private String id;
    private String profileImage;
    private String title;
    private String url;
    private String theDate;
    private LocalDateTime theDateFormatted;
    private List<String> content;
    private String tags;
    private Map<String, List<String>> ASOIAFBooksMentions;
    private String postHashCode;
    private LocalDateTime insertTs;
}
