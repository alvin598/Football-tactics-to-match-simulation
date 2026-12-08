/**
 */
package se.lnu.football.footballMM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tactics</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.Tactics#getFormation <em>Formation</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Tactics#getDepth <em>Depth</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.Tactics#getPassingStyle <em>Passing Style</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getTactics()
 * @model
 * @generated
 */
public interface Tactics extends EObject {
	/**
	 * Returns the value of the '<em><b>Formation</b></em>' attribute.
	 * The literals are from the enumeration {@link se.lnu.football.footballMM.Formation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Formation</em>' attribute.
	 * @see se.lnu.football.footballMM.Formation
	 * @see #setFormation(Formation)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTactics_Formation()
	 * @model required="true"
	 * @generated
	 */
	Formation getFormation();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Tactics#getFormation <em>Formation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Formation</em>' attribute.
	 * @see se.lnu.football.footballMM.Formation
	 * @see #getFormation()
	 * @generated
	 */
	void setFormation(Formation value);

	/**
	 * Returns the value of the '<em><b>Depth</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Depth</em>' attribute.
	 * @see #setDepth(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTactics_Depth()
	 * @model required="true"
	 * @generated
	 */
	int getDepth();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Tactics#getDepth <em>Depth</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Depth</em>' attribute.
	 * @see #getDepth()
	 * @generated
	 */
	void setDepth(int value);

	/**
	 * Returns the value of the '<em><b>Passing Style</b></em>' attribute.
	 * The literals are from the enumeration {@link se.lnu.football.footballMM.PassingStyle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Passing Style</em>' attribute.
	 * @see se.lnu.football.footballMM.PassingStyle
	 * @see #setPassingStyle(PassingStyle)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getTactics_PassingStyle()
	 * @model required="true"
	 * @generated
	 */
	PassingStyle getPassingStyle();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.Tactics#getPassingStyle <em>Passing Style</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Passing Style</em>' attribute.
	 * @see se.lnu.football.footballMM.PassingStyle
	 * @see #getPassingStyle()
	 * @generated
	 */
	void setPassingStyle(PassingStyle value);

} // Tactics
