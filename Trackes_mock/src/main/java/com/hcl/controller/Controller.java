package com.hcl.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.model.Track;
import com.hcl.service.TrackService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api")
public class Controller {
	
	@Autowired
	private TrackService service;
	
	@PostMapping("/create")
	public ResponseEntity<?> createTrack(@RequestBody Track track) {
	    Track createdTrack = service.createTrack(track);

	    if(createdTrack != null) {
	    	return ResponseEntity.status(HttpStatus.CREATED).body(createdTrack);
	    }
	    else {
	    	return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
	    }
	}
	
	@GetMapping("/track/{title}")
	public ResponseEntity<?> getByTiTle(@RequestParam String title){
		Optional<Track> track = service.getByTitle(title);
		if(track.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(track);
		}
		else {
			 return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	@GetMapping
	public ResponseEntity<List<Track>> getAllTracks(){
		List<Track> track = service.getAllTracks();
		return ResponseEntity.status(HttpStatus.OK).body(track);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTracks(@PathVariable int id){
		try {
		service.deleteTrack(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}catch (EntityNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	

}
