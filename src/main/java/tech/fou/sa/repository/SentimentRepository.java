package tech.fou.sa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.fou.sa.entities.Sentiment;
import tech.fou.sa.enums.TypeSentiment;

import java.util.List;

public interface SentimentRepository extends JpaRepository<Sentiment, Integer> {

    List<Sentiment> findByType(TypeSentiment type);
}
