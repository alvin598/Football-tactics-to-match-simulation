/**
 */
package se.lnu.football.footballMM;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Outfield Player</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.OutfieldPlayer#getShooting <em>Shooting</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.OutfieldPlayer#getDefending <em>Defending</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.OutfieldPlayer#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getOutfieldPlayer()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='ratingsInRange'"
 * @generated
 */
public interface OutfieldPlayer extends Player {
	/**
	 * Returns the value of the '<em><b>Shooting</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Shooting</em>' attribute.
	 * @see #setShooting(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getOutfieldPlayer_Shooting()
	 * @model required="true"
	 * @generated
	 */
	int getShooting();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.OutfieldPlayer#getShooting <em>Shooting</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Shooting</em>' attribute.
	 * @see #getShooting()
	 * @generated
	 */
	void setShooting(int value);

	/**
	 * Returns the value of the '<em><b>Defending</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Defending</em>' attribute.
	 * @see #setDefending(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getOutfieldPlayer_Defending()
	 * @model required="true"
	 * @generated
	 */
	int getDefending();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.OutfieldPlayer#getDefending <em>Defending</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Defending</em>' attribute.
	 * @see #getDefending()
	 * @generated
	 */
	void setDefending(int value);

	/**
	 * Returns the value of the '<em><b>Position</b></em>' attribute.
	 * The literals are from the enumeration {@link se.lnu.football.footballMM.Position}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position</em>' attribute.
	 * @see se.lnu.football.footballMM.Position
	 * @see #setPosition(Position)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getOutfieldPlayer_Position()
	 * @model required="true"
	 * @generated
	 */
	Position getPosition();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.OutfieldPlayer#getPosition <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position</em>' attribute.
	 * @see se.lnu.football.footballMM.Position
	 * @see #getPosition()
	 * @generated
	 */
	void setPosition(Position value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n        \tshooting &gt;= 1 and shooting &lt;= 99 and defending &gt;= 1 and defending &lt;= 99'"
	 * @generated
	 */
	boolean ratingsInRange(DiagnosticChain diagnostics, Map<Object, Object> context);

} // OutfieldPlayer
