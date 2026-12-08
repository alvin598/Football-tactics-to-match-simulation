/**
 */
package se.lnu.football.footballMM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Table Entry</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getTeam <em>Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getPlayed <em>Played</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getWon <em>Won</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getDrawn <em>Drawn</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getLost <em>Lost</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getGoalsFor <em>Goals For</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getGoalsAgainst <em>Goals Against</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.TableEntry#getPoints <em>Points</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry()
 * @model
 * @generated
 */
public interface TableEntry extends EObject {
	/**
	 * Returns the value of the '<em><b>Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Team</em>' reference.
	 * @see #setTeam(Team)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Team()
	 * @model
	 * @generated
	 */
	Team getTeam();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getTeam <em>Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Team</em>' reference.
	 * @see #getTeam()
	 * @generated
	 */
	void setTeam(Team value);

	/**
	 * Returns the value of the '<em><b>Played</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Played</em>' attribute.
	 * @see #setPlayed(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Played()
	 * @model required="true"
	 * @generated
	 */
	int getPlayed();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getPlayed <em>Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Played</em>' attribute.
	 * @see #getPlayed()
	 * @generated
	 */
	void setPlayed(int value);

	/**
	 * Returns the value of the '<em><b>Won</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Won</em>' attribute.
	 * @see #setWon(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Won()
	 * @model required="true"
	 * @generated
	 */
	int getWon();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getWon <em>Won</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Won</em>' attribute.
	 * @see #getWon()
	 * @generated
	 */
	void setWon(int value);

	/**
	 * Returns the value of the '<em><b>Drawn</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Drawn</em>' attribute.
	 * @see #setDrawn(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Drawn()
	 * @model required="true"
	 * @generated
	 */
	int getDrawn();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getDrawn <em>Drawn</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Drawn</em>' attribute.
	 * @see #getDrawn()
	 * @generated
	 */
	void setDrawn(int value);

	/**
	 * Returns the value of the '<em><b>Lost</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lost</em>' attribute.
	 * @see #setLost(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Lost()
	 * @model required="true"
	 * @generated
	 */
	int getLost();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getLost <em>Lost</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lost</em>' attribute.
	 * @see #getLost()
	 * @generated
	 */
	void setLost(int value);

	/**
	 * Returns the value of the '<em><b>Goals For</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Goals For</em>' attribute.
	 * @see #setGoalsFor(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_GoalsFor()
	 * @model required="true"
	 * @generated
	 */
	int getGoalsFor();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getGoalsFor <em>Goals For</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Goals For</em>' attribute.
	 * @see #getGoalsFor()
	 * @generated
	 */
	void setGoalsFor(int value);

	/**
	 * Returns the value of the '<em><b>Goals Against</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Goals Against</em>' attribute.
	 * @see #setGoalsAgainst(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_GoalsAgainst()
	 * @model required="true"
	 * @generated
	 */
	int getGoalsAgainst();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getGoalsAgainst <em>Goals Against</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Goals Against</em>' attribute.
	 * @see #getGoalsAgainst()
	 * @generated
	 */
	void setGoalsAgainst(int value);

	/**
	 * Returns the value of the '<em><b>Points</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Points</em>' attribute.
	 * @see #setPoints(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTableEntry_Points()
	 * @model required="true"
	 * @generated
	 */
	int getPoints();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.TableEntry#getPoints <em>Points</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Points</em>' attribute.
	 * @see #getPoints()
	 * @generated
	 */
	void setPoints(int value);

} // TableEntry
