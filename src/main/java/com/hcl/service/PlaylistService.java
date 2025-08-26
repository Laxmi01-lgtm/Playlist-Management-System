package com.hcl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.entity.Playlist;
import com.hcl.repository.PlaylistRepository;
@Component
public class PlaylistService {
	
	
	
	@Autowired
	private PlaylistRepository playlistRepository;
	
	public Playlist addItem(Playlist playlist) {
		
		return playlistRepository.save(playlist);
	}
	
	public List<Playlist> getItems(){
		
		return playlistRepository.findAll();
	}
	
	public Playlist getItemById(Long Id) {
		return playlistRepository.findById(Id).orElseThrow(()-> new RuntimeException("Playlist not found"));
	}
	
	public void DeleteItem(Long Id) {
		playlistRepository.deleteById(Id);
	}
	

}
