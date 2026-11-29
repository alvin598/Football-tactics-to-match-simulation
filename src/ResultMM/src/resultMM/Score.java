/**
 */
package resultMM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Score</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link resultMM.Score#getHomeGoals <em>Home Goals</em>}</li>
 *   <li>{@link resultMM.Score#getAwayGoals <em>Away Goals</em>}</li>
 *   <li>{@link resultMM.Score#getFrequency <em>Frequency</em>}</li>
 * </ul>
 *
 * @see resultMM.ResultMMPackage#getScore()
 * @model
 * @generated
 */
public interface Score extends EObject {
	/**
	 * Returns the value of the '<em><b>Home Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Goals</em>' attribute.
	 * @see #setHomeGoals(int)
	 * @see resultMM.ResultMMPackage#getScore_HomeGoals()
	 * @model required="true"
	 * @generated
	 */
	int getHomeGoals();

	/**
	 * Sets the value of the '{@link resultMM.Score#getHomeGoals <em>Home Goals</em>}' attribute.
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
	 * @see resultMM.ResultMMPackage#getScore_AwayGoals()
	 * @model required="true"
	 * @generated
	 */
	int getAwayGoals();

	/**
	 * Sets the value of the '{@link resultMM.Score#getAwayGoals <em>Away Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away Goals</em>' attribute.
	 * @see #getAwayGoals()
	 * @generated
	 */
	void setAwayGoals(int value);

	/**
	 * Returns the value of the '<em><b>Frequency</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Frequency</em>' attribute.
	 * @see #setFrequency(double)
	 * @see resultMM.ResultMMPackage#getScore_Frequency()
	 * @model required="true"
	 * @generated
	 */
	double getFrequency();

	/**
	 * Sets the value of the '{@link resultMM.Score#getFrequency <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Frequency</em>' attribute.
	 * @see #getFrequency()
	 * @generated
	 */
	void setFrequency(double value);

} // Score
