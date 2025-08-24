package com.hcl.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.model.Track;
import com.hcl.repository.TrackRepo;

@Service
public class TrackService {
	
	@Autowired
	private TrackRepo repository;
	
	public Track createTrack(Track track) {
		return repository.save(track);
	}
	
	public Optional<Track> getByTitle(String title){
		return repository.findByTitle(title);
	}
	
	public List<Track> getAllTracks() {
		return repository.findAll();
	}
	
	public void deleteTrack(int id) {
		repository.deleteById(id);
	}
	

}
