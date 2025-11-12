package com.example.demo.service;

import com.example.demo.dto.TrackCreateDto;
import com.example.demo.model.Track;
import com.example.demo.model.TrackModule;
import com.example.demo.repository.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TrackService {

    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    public List<Track> getAllTracks() {
        return trackRepository.findAll();
    }

    public Track getTrackById(UUID id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track não encontrada"));
    }

    public Track createTrack(TrackCreateDto dto) {
        Track track = new Track();
        track.setTitle(dto.getTitle());
        track.setLevel(dto.getLevel());
        track.setSkillsTarget(dto.getSkillsTarget());
        track.setDurationWeeks(dto.getDurationWeeks());
        
        if (dto.getModules() != null) {
            for (TrackCreateDto.ModuleDto moduleDto : dto.getModules()) {
                TrackModule module = new TrackModule();
                module.setTitle(moduleDto.getTitle());
                module.setLessons(moduleDto.getLessons());
                module.setTrack(track);
                track.getModules().add(module);
            }
        }
        
        return trackRepository.save(track);
    }
}
