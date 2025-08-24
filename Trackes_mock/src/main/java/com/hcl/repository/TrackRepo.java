package com.hcl.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcl.model.Track;

@Repository
public interface TrackRepo extends JpaRepository<Track, Integer>{
	
	Optional<Track> findByTitle(String title);

}
