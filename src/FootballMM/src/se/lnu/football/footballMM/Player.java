/**
 */
package se.lnu.football.footballMM;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Player</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.Player#getId <em>Id</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Player#getPassing <em>Passing</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getPlayer()
 * @model abstract="true"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore constraints='passingInRange'"
 * @generated
 */
public interface Player extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getPlayer_Id()
	 * @model id="true" required="true"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Player#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Passing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Passing</em>' attribute.
	 * @see #setPassing(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getPlayer_Passing()
	 * @model required="true"
	 * @generated
	 */
	int getPassing();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Player#getPassing <em>Passing</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Passing</em>' attribute.
	 * @see #getPassing()
	 * @generated
	 */
	void setPassing(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tpassing &gt;= 1 and passing &lt;= 99'"
	 * @generated
	 */
	boolean passingInRange(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Player
