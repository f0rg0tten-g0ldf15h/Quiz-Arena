package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.Questions.Question;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "av_question")
@Getter
@Setter
@NoArgsConstructor
public class AVquestions{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String questionText;

    @Column(nullable = false)
    private String correctAnswer;

    @Column(columnDefinition = "bytea")
    private byte[] file;

    @Column
    private String fileType;
}
