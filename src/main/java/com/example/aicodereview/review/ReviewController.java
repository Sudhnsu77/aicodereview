package com.example.aicodereview.review;


import com.example.aicodereview.analysis.AnalysisResult;
import com.example.aicodereview.analysis.PmdAnalyzer;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {
    // The form the user must fill in
    public record ReviewRequest(
            @NotBlank @Pattern(regexp = "[A-Za-z_]\\w*\\.java") String fileName,
            @NotBlank @Size(max = 100_000) String code) {}

    private final PmdAnalyzer analyzer;

    // Spring hands us the teacher here..
    public ReviewController(PmdAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    @PostMapping
    public AnalysisResult review(@Valid @RequestBody ReviewRequest request) {
        return analyzer.analyze(request.fileName(), request.code());
    }
}
