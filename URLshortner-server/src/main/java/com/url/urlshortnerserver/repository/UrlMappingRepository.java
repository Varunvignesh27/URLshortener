package com.url.urlshortnerserver.repository;

import com.url.urlshortnerserver.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping,Long> {
    
    Optional<UrlMapping> findByShortUrl(String shortUrl);
    Boolean existsByShortUrl(String shortUrl);

    @Modifying
    @Transactional
    @Query("DELETE FROM UrlMapping u WHERE u.expiredAt < :now")
    int deleteExpiredURLs(@Param("now") LocalDateTime now);

    @Modifying
    @Query("UPDATE UrlMapping u SET u.TotalClicks = u.TotalClicks+1 WHERE u.shortUrl = :shorturl")
    int incrementClicks(@Param("shorturl") String shorturl);
}
