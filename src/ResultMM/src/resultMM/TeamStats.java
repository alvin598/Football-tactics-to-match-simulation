/**
 */
package resultMM;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Team Stats</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link resultMM.TeamStats#getTeamName <em>Team Name</em>}</li>
 *   <li>{@link resultMM.TeamStats#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link resultMM.TeamStats#getPossession <em>Possession</em>}</li>
 * </ul>
 *
 * @see resultMM.ResultMMPackage#getTeamStats()
 * @model
 * @generated
 */
public interface TeamStats extends EObject {
	/**
	 * Returns the value of the '<em><b>Team Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Team Name</em>' attribute.
	 * @see #setTeamName(String)
	 * @see resultMM.ResultMMPackage#getTeamStats_TeamName()
	 * @model required="true"
	 * @generated
	 */
	String getTeamName();

	/**
	 * Sets the value of the '{@link resultMM.TeamStats#getTeamName <em>Team Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Team Name</em>' attribute.
	 * @see #getTeamName()
	 * @generated
	 */
	void setTeamName(String value);

	/**
	 * Returns the value of the '<em><b>Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Avg Goals</em>' attribute.
	 * @see #setAvgGoals(double)
	 * @see resultMM.ResultMMPackage#getTeamStats_AvgGoals()
	 * @model required="true"
	 * @generated
	 */
	double getAvgGoals();

	/**
	 * Sets the value of the '{@link resultMM.TeamStats#getAvgGoals <em>Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Goals</em>' attribute.
	 * @see #getAvgGoals()
	 * @generated
	 */
	void setAvgGoals(double value);

	/**
	 * Returns the value of the '<em><b>Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Possession</em>' attribute.
	 * @see #setPossession(double)
	 * @see resultMM.ResultMMPackage#getTeamStats_Possession()
	 * @model required="true"
	 * @generated
	 */
	double getPossession();

	/**
	 * Sets the value of the '{@link resultMM.TeamStats#getPossession <em>Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Possession</em>' attribute.
	 * @see #getPossession()
	 * @generated
	 */
	void setPossession(double value);

} // TeamStats
