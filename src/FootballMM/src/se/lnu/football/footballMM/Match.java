/**
 */
package se.lnu.football.footballMM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.Match#getMatchId <em>Match Id</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getRound <em>Round</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeTeam <em>Home Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayTeam <em>Away Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#isIsPlayed <em>Is Played</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeGoals <em>Home Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayGoals <em>Away Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeWinRate <em>Home Win Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getDrawRate <em>Draw Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayWinRate <em>Away Win Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAvgShots <em>Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAvgPasses <em>Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeAvgGoals <em>Home Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeAvgShots <em>Home Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomeAvgPasses <em>Home Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getHomePossession <em>Home Possession</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayAvgGoals <em>Away Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayAvgShots <em>Away Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayAvgPasses <em>Away Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Match#getAwayPossession <em>Away Possession</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch()
 * @model
 * @generated
 */
public interface Match extends EObject {
	/**
	 * Returns the value of the '<em><b>Match Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Match Id</em>' attribute.
	 * @see #setMatchId(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_MatchId()
	 * @model required="true"
	 * @generated
	 */
	int getMatchId();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getMatchId <em>Match Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Match Id</em>' attribute.
	 * @see #getMatchId()
	 * @generated
	 */
	void setMatchId(int value);

	/**
	 * Returns the value of the '<em><b>Round</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Round</em>' attribute.
	 * @see #setRound(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_Round()
	 * @model required="true"
	 * @generated
	 */
	int getRound();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getRound <em>Round</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Round</em>' attribute.
	 * @see #getRound()
	 * @generated
	 */
	void setRound(int value);

	/**
	 * Returns the value of the '<em><b>Home Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Team</em>' reference.
	 * @see #setHomeTeam(Team)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeTeam()
	 * @model required="true"
	 * @generated
	 */
	Team getHomeTeam();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeTeam <em>Home Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Team</em>' reference.
	 * @see #getHomeTeam()
	 * @generated
	 */
	void setHomeTeam(Team value);

	/**
	 * Returns the value of the '<em><b>Away Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Team</em>' reference.
	 * @see #setAwayTeam(Team)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayTeam()
	 * @model required="true"
	 * @generated
	 */
	Team getAwayTeam();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayTeam <em>Away Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Team</em>' reference.
	 * @see #getAwayTeam()
	 * @generated
	 */
	void setAwayTeam(Team value);

	/**
	 * Returns the value of the '<em><b>Is Played</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is Played</em>' attribute.
	 * @see #setIsPlayed(boolean)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_IsPlayed()
	 * @model required="true"
	 * @generated
	 */
	boolean isIsPlayed();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#isIsPlayed <em>Is Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Played</em>' attribute.
	 * @see #isIsPlayed()
	 * @generated
	 */
	void setIsPlayed(boolean value);

	/**
	 * Returns the value of the '<em><b>Home Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Goals</em>' attribute.
	 * @see #setHomeGoals(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeGoals()
	 * @model required="true"
	 * @generated
	 */
	int getHomeGoals();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeGoals <em>Home Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Goals</em>' attribute.
	 * @see #getHomeGoals()
	 * @generated
	 */
	void setHomeGoals(int value);

	/**
	 * Returns the value of the '<em><b>Away Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Goals</em>' attribute.
	 * @see #setAwayGoals(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayGoals()
	 * @model required="true"
	 * @generated
	 */
	int getAwayGoals();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayGoals <em>Away Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Goals</em>' attribute.
	 * @see #getAwayGoals()
	 * @generated
	 */
	void setAwayGoals(int value);

	/**
	 * Returns the value of the '<em><b>Home Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Win Rate</em>' attribute.
	 * @see #setHomeWinRate(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeWinRate()
	 * @model required="true"
	 * @generated
	 */
	double getHomeWinRate();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeWinRate <em>Home Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Win Rate</em>' attribute.
	 * @see #getHomeWinRate()
	 * @generated
	 */
	void setHomeWinRate(double value);

	/**
	 * Returns the value of the '<em><b>Draw Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Draw Rate</em>' attribute.
	 * @see #setDrawRate(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_DrawRate()
	 * @model required="true"
	 * @generated
	 */
	double getDrawRate();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getDrawRate <em>Draw Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Draw Rate</em>' attribute.
	 * @see #getDrawRate()
	 * @generated
	 */
	void setDrawRate(double value);

	/**
	 * Returns the value of the '<em><b>Away Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Win Rate</em>' attribute.
	 * @see #setAwayWinRate(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayWinRate()
	 * @model required="true"
	 * @generated
	 */
	double getAwayWinRate();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayWinRate <em>Away Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Win Rate</em>' attribute.
	 * @see #getAwayWinRate()
	 * @generated
	 */
	void setAwayWinRate(double value);

	/**
	 * Returns the value of the '<em><b>Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Avg Goals</em>' attribute.
	 * @see #setAvgGoals(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AvgGoals()
	 * @model required="true"
	 * @generated
	 */
	double getAvgGoals();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAvgGoals <em>Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Goals</em>' attribute.
	 * @see #getAvgGoals()
	 * @generated
	 */
	void setAvgGoals(double value);

	/**
	 * Returns the value of the '<em><b>Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Avg Shots</em>' attribute.
	 * @see #setAvgShots(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AvgShots()
	 * @model required="true"
	 * @generated
	 */
	double getAvgShots();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAvgShots <em>Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Shots</em>' attribute.
	 * @see #getAvgShots()
	 * @generated
	 */
	void setAvgShots(double value);

	/**
	 * Returns the value of the '<em><b>Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Avg Passes</em>' attribute.
	 * @see #setAvgPasses(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AvgPasses()
	 * @model required="true"
	 * @generated
	 */
	double getAvgPasses();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAvgPasses <em>Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Passes</em>' attribute.
	 * @see #getAvgPasses()
	 * @generated
	 */
	void setAvgPasses(double value);

	/**
	 * Returns the value of the '<em><b>Home Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Avg Goals</em>' attribute.
	 * @see #setHomeAvgGoals(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeAvgGoals()
	 * @model required="true"
	 * @generated
	 */
	double getHomeAvgGoals();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeAvgGoals <em>Home Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Avg Goals</em>' attribute.
	 * @see #getHomeAvgGoals()
	 * @generated
	 */
	void setHomeAvgGoals(double value);

	/**
	 * Returns the value of the '<em><b>Home Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Avg Shots</em>' attribute.
	 * @see #setHomeAvgShots(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeAvgShots()
	 * @model required="true"
	 * @generated
	 */
	double getHomeAvgShots();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeAvgShots <em>Home Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Avg Shots</em>' attribute.
	 * @see #getHomeAvgShots()
	 * @generated
	 */
	void setHomeAvgShots(double value);

	/**
	 * Returns the value of the '<em><b>Home Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Avg Passes</em>' attribute.
	 * @see #setHomeAvgPasses(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomeAvgPasses()
	 * @model required="true"
	 * @generated
	 */
	double getHomeAvgPasses();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomeAvgPasses <em>Home Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Avg Passes</em>' attribute.
	 * @see #getHomeAvgPasses()
	 * @generated
	 */
	void setHomeAvgPasses(double value);

	/**
	 * Returns the value of the '<em><b>Home Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Possession</em>' attribute.
	 * @see #setHomePossession(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_HomePossession()
	 * @model required="true"
	 * @generated
	 */
	double getHomePossession();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getHomePossession <em>Home Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home Possession</em>' attribute.
	 * @see #getHomePossession()
	 * @generated
	 */
	void setHomePossession(double value);

	/**
	 * Returns the value of the '<em><b>Away Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Avg Goals</em>' attribute.
	 * @see #setAwayAvgGoals(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayAvgGoals()
	 * @model required="true"
	 * @generated
	 */
	double getAwayAvgGoals();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayAvgGoals <em>Away Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Avg Goals</em>' attribute.
	 * @see #getAwayAvgGoals()
	 * @generated
	 */
	void setAwayAvgGoals(double value);

	/**
	 * Returns the value of the '<em><b>Away Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Avg Shots</em>' attribute.
	 * @see #setAwayAvgShots(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayAvgShots()
	 * @model required="true"
	 * @generated
	 */
	double getAwayAvgShots();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayAvgShots <em>Away Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Avg Shots</em>' attribute.
	 * @see #getAwayAvgShots()
	 * @generated
	 */
	void setAwayAvgShots(double value);

	/**
	 * Returns the value of the '<em><b>Away Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Avg Passes</em>' attribute.
	 * @see #setAwayAvgPasses(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayAvgPasses()
	 * @model required="true"
	 * @generated
	 */
	double getAwayAvgPasses();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayAvgPasses <em>Away Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Avg Passes</em>' attribute.
	 * @see #getAwayAvgPasses()
	 * @generated
	 */
	void setAwayAvgPasses(double value);

	/**
	 * Returns the value of the '<em><b>Away Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away Possession</em>' attribute.
	 * @see #setAwayPossession(double)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getMatch_AwayPossession()
	 * @model required="true"
	 * @generated
	 */
	double getAwayPossession();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Match#getAwayPossession <em>Away Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Possession</em>' attribute.
	 * @see #getAwayPossession()
	 * @generated
	 */
	void setAwayPossession(double value);

} // Match
