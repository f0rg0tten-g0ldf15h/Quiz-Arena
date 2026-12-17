package com.backend.Quiz.RapidFireRound.RapidFireQuestions;


import com.backend.Quiz.Questions.Category;
import com.backend.Quiz.Questions.Round;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "rapid_fire_questions")
@Getter
@Setter
@NoArgsConstructor
public class RapidFireQuestions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String questionText;

    @Column(nullable = false)
    private String correctAnswer;

    @Column(nullable = false)
    private Integer Set;
}
