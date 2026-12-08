/**
 */
package se.lnu.football.footballMM;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Team</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.Team#getName <em>Name</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Team#getPlayer <em>Player</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Team#getTactics <em>Tactics</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getTeam()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='oneGoalkeeper'"
 * @generated
 */
public interface Team extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTeam_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Team#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Player</b></em>' containment reference list.
	 * The list contents are of type {@link se.lnu.football.footballMM.Player}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Player</em>' containment reference list.
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTeam_Player()
	 * @model containment="true" lower="11" upper="11"
	 * @generated
	 */
	EList<Player> getPlayer();

	/**
	 * Returns the value of the '<em><b>Tactics</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tactics</em>' containment reference.
	 * @see #setTactics(Tactics)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTeam_Tactics()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Tactics getTactics();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Team#getTactics <em>Tactics</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Tactics</em>' containment reference.
	 * @see #getTactics()
	 * @generated
	 */
	void setTactics(Tactics value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tplayer-&gt;selectByKind(GoalKeeper)-&gt;size() = 1'"
	 * @generated
	 */
	boolean oneGoalkeeper(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Team
