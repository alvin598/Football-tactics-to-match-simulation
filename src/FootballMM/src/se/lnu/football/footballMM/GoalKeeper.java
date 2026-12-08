/**
 */
package se.lnu.football.footballMM;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Goal Keeper</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.GoalKeeper#getGoalkeeping <em>Goalkeeping</em>}</li>
 * </ul>
 *
 * @see se.lnu.football.footballMM.FootballMMPackage#getGoalKeeper()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='goalkeepingInRange'"
 * @generated
 */
public interface GoalKeeper extends Player {
	/**
	 * Returns the value of the '<em><b>Goalkeeping</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Goalkeeping</em>' attribute.
	 * @see #setGoalkeeping(int)
	 * @see se.lnu.football.footballMM.FootballMMPackage#getGoalKeeper_Goalkeeping()
	 * @model required="true"
	 * @generated
	 */
	int getGoalkeeping();

	/**
	 * Sets the value of the '{@link se.lnu.football.footballMM.GoalKeeper#getGoalkeeping <em>Goalkeeping</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Goalkeeping</em>' attribute.
	 * @see #getGoalkeeping()
	 * @generated
	 */
	void setGoalkeeping(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tgoalkeeping &gt;= 1 and goalkeeping &lt;= 99'"
	 * @generated
	 */
	boolean goalkeepingInRange(DiagnosticChain diagnostics, Map<Object, Object> context);

} // GoalKeeper
