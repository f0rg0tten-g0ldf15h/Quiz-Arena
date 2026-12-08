package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.Questions.Question;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "av_question")
@Getter
@Setter
public class AVquestion extends Question {

    @Column
    private String filePath;
}
