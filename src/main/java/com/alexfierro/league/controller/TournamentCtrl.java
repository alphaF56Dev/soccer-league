/**
 * 
 */
package com.alexfierro.league.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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

import com.alexfierro.league.entity.Tournament;
import com.alexfierro.league.service.TournamentService;

/**
 * @author alpha
 *
 */
@RestController
@RequestMapping("/tournaments")
public class TournamentCtrl extends MainCtrl {
	@Autowired
	private TournamentService tournamentService;

	@GetMapping("/list-tournaments")
	public ResponseEntity<?> listTournaments() {
		if (!hasAccess()) {
			return new ResponseEntity<>("Access not allowed", HttpStatus.FORBIDDEN);
		}
		return new ResponseEntity<>(tournamentService.listTournaments(), HttpStatus.OK);
	}

	@GetMapping("/get-tournament-by-id/{tournamentId}")
	public ResponseEntity<?> getTournamentById(@PathVariable Long tournamentId) {
		if (!hasAccess()) {
			return new ResponseEntity<>("Access not allowed", HttpStatus.FORBIDDEN);
		}

		Optional<Tournament> tournament = tournamentService.findTournamentById(tournamentId);
		if (tournament.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(tournament.get(), HttpStatus.OK);
	}

	@PostMapping("/save-tournament")
	public ResponseEntity<?> saveTournament(@RequestBody Tournament tournament) {
		if (!hasAccess()) {
			return new ResponseEntity<>("Access not allowed", HttpStatus.FORBIDDEN);
		}

		try {
			return new ResponseEntity<>(tournamentService.saveTournament(tournament), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete-tournament/{tournamentId}")
	public ResponseEntity<?> deleteTournament(@PathVariable Long tournamentId) {
		if (!hasAccess()) {
			return new ResponseEntity<>("Access not allowed", HttpStatus.FORBIDDEN);
		}

		try {
			tournamentService.deleteTournament(tournamentId);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/active-tournaments")
	public ResponseEntity<?> findActiveTournaments(@RequestParam("date") String date) {
		if (!hasAccess()) {
			return new ResponseEntity<>("Access not allowed", HttpStatus.FORBIDDEN);
		}

		try {
			LocalDate parsedDate = LocalDate.parse(date, DATE_FORMATTER);
			return new ResponseEntity<>(
					tournamentService.findActiveTournaments(Date.valueOf(parsedDate)),
					HttpStatus.OK);
		} catch (DateTimeParseException e) {
			return new ResponseEntity<>("Date must use the dd/MM/yyyy format", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
