package com.hcl.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.Playlist;
import com.hcl.service.PlaylistService;

@RestController
@RequestMapping("/v1/playlists")
public class PlaylistController {
	@Autowired
	private PlaylistService playlistService;
	
	@PostMapping
	public ResponseEntity<Playlist> createPlaylist(@RequestBody Playlist playlist){
		Playlist playlist1 = playlistService.addItem(playlist);
		return new ResponseEntity<>(playlist1,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Playlist>> getPlaylist(){
		List<Playlist> playlist = playlistService.getItems();
		return new ResponseEntity<>(playlist,HttpStatus.OK);
		
	}
	
	@GetMapping("/{playlistId}")
	public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long playlistId){
		Playlist playlist = playlistService.getItemById(playlistId);
		
		if (playlist == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return new ResponseEntity<>(playlist,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{playlistId}")
	public ResponseEntity<?> deleteItemById(@PathVariable Long playlistId){
		playlistService.DeleteItem(playlistId);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully");
	}


}
