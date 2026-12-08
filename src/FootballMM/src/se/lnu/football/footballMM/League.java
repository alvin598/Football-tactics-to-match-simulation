/**
 */
package se.lnu.football.footballMM;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>League</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.League#getName <em>Name</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.League#getTeam <em>Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.League#getNumOfLegs <em>Num Of Legs</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.League#getNumOfRuns <em>Num Of Runs</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.League#getMatch <em>Match</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.League#getTable <em>Table</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='validLegs'"
 * @generated
 */
public interface League extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.League#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Team</b></em>' containment reference list.
	 * The list contents are of type {@link se.lnu.football.footballMM.Team}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Team</em>' containment reference list.
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_Team()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<Team> getTeam();

	/**
	 * Returns the value of the '<em><b>Num Of Legs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Num Of Legs</em>' attribute.
	 * @see #setNumOfLegs(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_NumOfLegs()
	 * @model required="true"
	 * @generated
	 */
	int getNumOfLegs();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.League#getNumOfLegs <em>Num Of Legs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Num Of Legs</em>' attribute.
	 * @see #getNumOfLegs()
	 * @generated
	 */
	void setNumOfLegs(int value);

	/**
	 * Returns the value of the '<em><b>Num Of Runs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Num Of Runs</em>' attribute.
	 * @see #setNumOfRuns(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_NumOfRuns()
	 * @model required="true"
	 * @generated
	 */
	int getNumOfRuns();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.League#getNumOfRuns <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Num Of Runs</em>' attribute.
	 * @see #getNumOfRuns()
	 * @generated
	 */
	void setNumOfRuns(int value);

	/**
	 * Returns the value of the '<em><b>Match</b></em>' containment reference list.
	 * The list contents are of type {@link se.lnu.football.footballMM.Match}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Match</em>' containment reference list.
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_Match()
	 * @model containment="true"
	 * @generated
	 */
	EList<Match> getMatch();

	/**
	 * Returns the value of the '<em><b>Table</b></em>' containment reference list.
	 * The list contents are of type {@link se.lnu.football.footballMM.TableEntry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Table</em>' containment reference list.
	 * @see se.lnu.football.footballMM.FootballMMPackage#getLeague_Table()
	 * @model containment="true"
	 * @generated
	 */
	EList<TableEntry> getTable();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tnumOfRuns &gt; 0'"
	 * @generated
	 */
	boolean positiveRuns(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tteam-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean uniqueTeamNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tteam-&gt;size() &gt;= 2 and team-&gt;size().mod(2) = 0'"
	 * @generated
	 */
	boolean evenTeams(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tnumOfLegs = 1 or numOfLegs = 2'"
	 * @generated
	 */
	boolean validLegs(DiagnosticChain diagnostics, Map<Object, Object> context);

} // League
