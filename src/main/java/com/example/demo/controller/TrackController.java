package com.example.demo.controller;

import com.example.demo.dto.TrackCreateDto;
import com.example.demo.dto.TrackListResponse;
import com.example.demo.model.Track;
import com.example.demo.service.TrackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tracks")
public class TrackController {

    private final TrackService trackService;

    public TrackController(TrackService trackService) {
        this.trackService = trackService;
    }

    @GetMapping
    public ResponseEntity<TrackListResponse> getAllTracks() {
        List<Track> tracks = trackService.getAllTracks();
        return ResponseEntity.ok(new TrackListResponse(tracks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Track> getTrackById(@PathVariable UUID id) {
        Track track = trackService.getTrackById(id);
        return ResponseEntity.ok(track);
    }

    @PostMapping
    public ResponseEntity<Track> createTrack(@RequestBody TrackCreateDto dto) {
        Track track = trackService.createTrack(dto);
        return ResponseEntity.ok(track);
    }
}
