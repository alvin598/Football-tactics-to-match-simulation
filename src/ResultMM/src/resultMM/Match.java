/**
 */
package resultMM;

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
 *   <li>{@link resultMM.Match#getMatchId <em>Match Id</em>}</li>
 *   <li>{@link resultMM.Match#getNumOfRuns <em>Num Of Runs</em>}</li>
 *   <li>{@link resultMM.Match#getHomeWinRate <em>Home Win Rate</em>}</li>
 *   <li>{@link resultMM.Match#getDrawRate <em>Draw Rate</em>}</li>
 *   <li>{@link resultMM.Match#getAwayWinRate <em>Away Win Rate</em>}</li>
 *   <li>{@link resultMM.Match#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link resultMM.Match#getAvgShots <em>Avg Shots</em>}</li>
 *   <li>{@link resultMM.Match#getShotConversion <em>Shot Conversion</em>}</li>
 *   <li>{@link resultMM.Match#getAvgPasses <em>Avg Passes</em>}</li>
 *   <li>{@link resultMM.Match#getPassCompletion <em>Pass Completion</em>}</li>
 *   <li>{@link resultMM.Match#getHome <em>Home</em>}</li>
 *   <li>{@link resultMM.Match#getAway <em>Away</em>}</li>
 *   <li>{@link resultMM.Match#getMostCommonScore <em>Most Common Score</em>}</li>
 * </ul>
 *
 * @see resultMM.ResultMMPackage#getMatch()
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
	 * @see resultMM.ResultMMPackage#getMatch_MatchId()
	 * @model required="true"
	 * @generated
	 */
	int getMatchId();

	/**
	 * Sets the value of the '{@link resultMM.Match#getMatchId <em>Match Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Match Id</em>' attribute.
	 * @see #getMatchId()
	 * @generated
	 */
	void setMatchId(int value);

	/**
	 * Returns the value of the '<em><b>Num Of Runs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Num Of Runs</em>' attribute.
	 * @see #setNumOfRuns(int)
	 * @see resultMM.ResultMMPackage#getMatch_NumOfRuns()
	 * @model required="true"
	 * @generated
	 */
	int getNumOfRuns();

	/**
	 * Sets the value of the '{@link resultMM.Match#getNumOfRuns <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Num Of Runs</em>' attribute.
	 * @see #getNumOfRuns()
	 * @generated
	 */
	void setNumOfRuns(int value);

	/**
	 * Returns the value of the '<em><b>Home Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home Win Rate</em>' attribute.
	 * @see #setHomeWinRate(double)
	 * @see resultMM.ResultMMPackage#getMatch_HomeWinRate()
	 * @model required="true"
	 * @generated
	 */
	double getHomeWinRate();

	/**
	 * Sets the value of the '{@link resultMM.Match#getHomeWinRate <em>Home Win Rate</em>}' attribute.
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
	 * @see resultMM.ResultMMPackage#getMatch_DrawRate()
	 * @model required="true"
	 * @generated
	 */
	double getDrawRate();

	/**
	 * Sets the value of the '{@link resultMM.Match#getDrawRate <em>Draw Rate</em>}' attribute.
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
	 * @see resultMM.ResultMMPackage#getMatch_AwayWinRate()
	 * @model required="true"
	 * @generated
	 */
	double getAwayWinRate();

	/**
	 * Sets the value of the '{@link resultMM.Match#getAwayWinRate <em>Away Win Rate</em>}' attribute.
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
	 * @see resultMM.ResultMMPackage#getMatch_AvgGoals()
	 * @model required="true"
	 * @generated
	 */
	double getAvgGoals();

	/**
	 * Sets the value of the '{@link resultMM.Match#getAvgGoals <em>Avg Goals</em>}' attribute.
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
	 * @see resultMM.ResultMMPackage#getMatch_AvgShots()
	 * @model required="true"
	 * @generated
	 */
	double getAvgShots();

	/**
	 * Sets the value of the '{@link resultMM.Match#getAvgShots <em>Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Shots</em>' attribute.
	 * @see #getAvgShots()
	 * @generated
	 */
	void setAvgShots(double value);

	/**
	 * Returns the value of the '<em><b>Shot Conversion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Shot Conversion</em>' attribute.
	 * @see #setShotConversion(double)
	 * @see resultMM.ResultMMPackage#getMatch_ShotConversion()
	 * @model required="true"
	 * @generated
	 */
	double getShotConversion();

	/**
	 * Sets the value of the '{@link resultMM.Match#getShotConversion <em>Shot Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Shot Conversion</em>' attribute.
	 * @see #getShotConversion()
	 * @generated
	 */
	void setShotConversion(double value);

	/**
	 * Returns the value of the '<em><b>Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Avg Passes</em>' attribute.
	 * @see #setAvgPasses(double)
	 * @see resultMM.ResultMMPackage#getMatch_AvgPasses()
	 * @model required="true"
	 * @generated
	 */
	double getAvgPasses();

	/**
	 * Sets the value of the '{@link resultMM.Match#getAvgPasses <em>Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Avg Passes</em>' attribute.
	 * @see #getAvgPasses()
	 * @generated
	 */
	void setAvgPasses(double value);

	/**
	 * Returns the value of the '<em><b>Pass Completion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pass Completion</em>' attribute.
	 * @see #setPassCompletion(double)
	 * @see resultMM.ResultMMPackage#getMatch_PassCompletion()
	 * @model required="true"
	 * @generated
	 */
	double getPassCompletion();

	/**
	 * Sets the value of the '{@link resultMM.Match#getPassCompletion <em>Pass Completion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pass Completion</em>' attribute.
	 * @see #getPassCompletion()
	 * @generated
	 */
	void setPassCompletion(double value);

	/**
	 * Returns the value of the '<em><b>Home</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Home</em>' containment reference.
	 * @see #setHome(TeamStats)
	 * @see resultMM.ResultMMPackage#getMatch_Home()
	 * @model containment="true" required="true"
	 * @generated
	 */
	TeamStats getHome();

	/**
	 * Sets the value of the '{@link resultMM.Match#getHome <em>Home</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Home</em>' containment reference.
	 * @see #getHome()
	 * @generated
	 */
	void setHome(TeamStats value);

	/**
	 * Returns the value of the '<em><b>Away</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Away</em>' containment reference.
	 * @see #setAway(TeamStats)
	 * @see resultMM.ResultMMPackage#getMatch_Away()
	 * @model containment="true" required="true"
	 * @generated
	 */
	TeamStats getAway();

	/**
	 * Sets the value of the '{@link resultMM.Match#getAway <em>Away</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Away</em>' containment reference.
	 * @see #getAway()
	 * @generated
	 */
	void setAway(TeamStats value);

	/**
	 * Returns the value of the '<em><b>Most Common Score</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Most Common Score</em>' containment reference.
	 * @see #setMostCommonScore(Score)
	 * @see resultMM.ResultMMPackage#getMatch_MostCommonScore()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Score getMostCommonScore();

	/**
	 * Sets the value of the '{@link resultMM.Match#getMostCommonScore <em>Most Common Score</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Most Common Score</em>' containment reference.
	 * @see #getMostCommonScore()
	 * @generated
	 */
	void setMostCommonScore(Score value);

} // Match
