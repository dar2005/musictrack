package com.cg.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cg.entity.Track;

@Repository
public interface TrackRepository extends JpaRepository<Track, Long> {

    public Track save(Track track);
    public List<Track> findAll();
    public Optional<Track> findById(Long id);
    public List<Track> findByTitle(String title);
    @Query("from Track where title = :title")
    public List<Track> getTracksByTitle(@Param("title") String title);
}