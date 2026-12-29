/**
 * 
 */
package com.alexfierro.league.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author alpha
 *
 */
@Table(name = "tournament")
@Entity
public class Tournament {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_tournament")
	private Long idTournament;
	
	@OneToOne
	@JoinColumn(name = "id_category_league", referencedColumnName = "id_category_league")
	private CategoryLeague idCategoryLeague;
	
	@Column(name = "tournament_name")
	private String tournamentName;
	
	@Column(name="start_date")
	private Date startDate;
	
	@Column(name = "end_date")
	private Date endDate;
	
	@Column(name = "match_days")
	private String matchDays;

	public Long getIdTournament() {
		return idTournament;
	}

	public void setIdTournament(Long idTournament) {
		this.idTournament = idTournament;
	}

	public CategoryLeague getIdCategoryLeague() {
		return idCategoryLeague;
	}

	public void setIdCategoryLeague(CategoryLeague idCategoryLeague) {
		this.idCategoryLeague = idCategoryLeague;
	}

	public String getTournamentName() {
		return tournamentName;
	}

	public void setTournamentName(String tournamentName) {
		this.tournamentName = tournamentName;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getMatchDays() {
		return matchDays;
	}

	public void setMatchDays(String matchDays) {
		this.matchDays = matchDays;
	}
}
