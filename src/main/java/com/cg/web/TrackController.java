package com.cg.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Track;
import com.cg.repo.TrackRepository;

@RestController
@RequestMapping("/music")
public class TrackController {

    @Autowired
    private TrackRepository trackRepository;

    @PostMapping("/tracks")
    public ResponseEntity<String> addTrack(@RequestBody Track track) {
        trackRepository.save(track);
        return new ResponseEntity<>("Track Added", HttpStatus.CREATED);  
    }

    @GetMapping("/tracks")
    public ResponseEntity<List<Track>> getTracks() {
        List<Track> tracks = trackRepository.findAll();
        return new ResponseEntity<>(tracks, HttpStatus.OK);  
    }

    @GetMapping("/tracks/search")
    public ResponseEntity<List<Track>> getTracksByTitle(@RequestParam String title) {
        List<Track> tracks = trackRepository.findByTitle(title);
        return new ResponseEntity<>(tracks, HttpStatus.OK); 
    }
    @GetMapping("/tracks/{id}")
    public ResponseEntity<Object> getTrack(@PathVariable Long id) {
        Optional<Track> track = trackRepository.findById(id);
        if (track.isPresent()) {
            return new ResponseEntity<>(track.get(), HttpStatus.OK);              
        } else {
            return new ResponseEntity<>("Track not found", HttpStatus.NOT_FOUND); 
        }
    }
}