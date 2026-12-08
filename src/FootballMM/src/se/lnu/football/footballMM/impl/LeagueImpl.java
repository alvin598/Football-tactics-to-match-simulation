/**
 */
package se.lnu.football.footballMM.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.collection.CollectionSizeOperation;

import org.eclipse.ocl.pivot.library.numeric.NumericModOperation;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.FootballMMTables;
import se.lnu.football.footballMM.League;
import se.lnu.football.footballMM.Match;
import se.lnu.football.footballMM.TableEntry;
import se.lnu.football.footballMM.Team;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>League</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getName <em>Name</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getTeam <em>Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getNumOfLegs <em>Num Of Legs</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getNumOfRuns <em>Num Of Runs</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getMatch <em>Match</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.LeagueImpl#getTable <em>Table</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LeagueImpl extends MinimalEObjectImpl.Container implements League {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getTeam() <em>Team</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTeam()
	 * @generated
	 * @ordered
	 */
	protected EList<Team> team;

	/**
	 * The default value of the '{@link #getNumOfLegs() <em>Num Of Legs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfLegs()
	 * @generated
	 * @ordered
	 */
	protected static final int NUM_OF_LEGS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNumOfLegs() <em>Num Of Legs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfLegs()
	 * @generated
	 * @ordered
	 */
	protected int numOfLegs = NUM_OF_LEGS_EDEFAULT;

	/**
	 * The default value of the '{@link #getNumOfRuns() <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfRuns()
	 * @generated
	 * @ordered
	 */
	protected static final int NUM_OF_RUNS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNumOfRuns() <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfRuns()
	 * @generated
	 * @ordered
	 */
	protected int numOfRuns = NUM_OF_RUNS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getMatch() <em>Match</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMatch()
	 * @generated
	 * @ordered
	 */
	protected EList<Match> match;

	/**
	 * The cached value of the '{@link #getTable() <em>Table</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTable()
	 * @generated
	 * @ordered
	 */
	protected EList<TableEntry> table;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LeagueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.LEAGUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.LEAGUE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Team> getTeam() {
		if (team == null) {
			team = new EObjectContainmentEList<Team>(Team.class, this, FootballMMPackage.LEAGUE__TEAM);
		}
		return team;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNumOfLegs() {
		return numOfLegs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNumOfLegs(int newNumOfLegs) {
		int oldNumOfLegs = numOfLegs;
		numOfLegs = newNumOfLegs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.LEAGUE__NUM_OF_LEGS, oldNumOfLegs,
					numOfLegs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNumOfRuns() {
		return numOfRuns;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNumOfRuns(int newNumOfRuns) {
		int oldNumOfRuns = numOfRuns;
		numOfRuns = newNumOfRuns;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.LEAGUE__NUM_OF_RUNS, oldNumOfRuns,
					numOfRuns));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Match> getMatch() {
		if (match == null) {
			match = new EObjectContainmentEList<Match>(Match.class, this, FootballMMPackage.LEAGUE__MATCH);
		}
		return match;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TableEntry> getTable() {
		if (table == null) {
			table = new EObjectContainmentEList<TableEntry>(TableEntry.class, this, FootballMMPackage.LEAGUE__TABLE);
		}
		return table;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean positiveRuns(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "League::positiveRuns";
		try {
			/**
			 *
			 * inv positiveRuns:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = numOfRuns > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.LEAGUE___POSITIVE_RUNS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int numOfRuns = this.getNumOfRuns();
				final /*@NonInvalid*/ IntegerValue BOXED_numOfRuns = ValueUtil.integerValueOf(numOfRuns);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_numOfRuns, FootballMMTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, FootballMMTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean uniqueTeamNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "League::uniqueTeamNames";
		try {
			/**
			 *
			 * inv uniqueTeamNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = team->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.LEAGUE___UNIQUE_TEAM_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Team> team = this.getTeam();
				final /*@NonInvalid*/ OrderedSetValue BOXED_team = idResolver
						.createOrderedSetOfAll(FootballMMTables.ORD_CLSSid_Team, team);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(FootballMMTables.ORD_CLSSid_Team);
				Iterator<Object> ITERATOR__1 = BOXED_team.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Team _1 = (Team) ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(name);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, FootballMMTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean evenTeams(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "League::evenTeams";
		try {
			/**
			 *
			 * inv evenTeams:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = team->size() >= 2 and team->size().mod(2) = 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.LEAGUE___EVEN_TEAMS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Team> team = this.getTeam();
				final /*@NonInvalid*/ OrderedSetValue BOXED_team = idResolver
						.createOrderedSetOfAll(FootballMMTables.ORD_CLSSid_Team, team);
				final /*@NonInvalid*/ IntegerValue size = CollectionSizeOperation.INSTANCE.evaluate(BOXED_team);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, size, FootballMMTables.INT_2).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ IntegerValue mod = NumericModOperation.INSTANCE.evaluate(size,
							FootballMMTables.INT_2);
					final /*@NonInvalid*/ boolean eq = mod.equals(FootballMMTables.INT_0);
					if (!eq) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, FootballMMTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean validLegs(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "League::validLegs";
		try {
			/**
			 *
			 * inv validLegs:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = numOfLegs = 1 or numOfLegs = 2
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.LEAGUE___VALID_LEGS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int numOfLegs_0 = this.getNumOfLegs();
				final /*@NonInvalid*/ IntegerValue BOXED_numOfLegs_0 = ValueUtil.integerValueOf(numOfLegs_0);
				final /*@NonInvalid*/ boolean eq = BOXED_numOfLegs_0.equals(FootballMMTables.INT_1);
				final /*@NonInvalid*/ Boolean result;
				if (eq) {
					result = ValueUtil.TRUE_VALUE;
				} else {
					final /*@NonInvalid*/ boolean eq_0 = BOXED_numOfLegs_0.equals(FootballMMTables.INT_2);
					if (eq_0) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						result = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, FootballMMTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case FootballMMPackage.LEAGUE__TEAM:
			return ((InternalEList<?>) getTeam()).basicRemove(otherEnd, msgs);
		case FootballMMPackage.LEAGUE__MATCH:
			return ((InternalEList<?>) getMatch()).basicRemove(otherEnd, msgs);
		case FootballMMPackage.LEAGUE__TABLE:
			return ((InternalEList<?>) getTable()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case FootballMMPackage.LEAGUE__NAME:
			return getName();
		case FootballMMPackage.LEAGUE__TEAM:
			return getTeam();
		case FootballMMPackage.LEAGUE__NUM_OF_LEGS:
			return getNumOfLegs();
		case FootballMMPackage.LEAGUE__NUM_OF_RUNS:
			return getNumOfRuns();
		case FootballMMPackage.LEAGUE__MATCH:
			return getMatch();
		case FootballMMPackage.LEAGUE__TABLE:
			return getTable();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case FootballMMPackage.LEAGUE__NAME:
			setName((String) newValue);
			return;
		case FootballMMPackage.LEAGUE__TEAM:
			getTeam().clear();
			getTeam().addAll((Collection<? extends Team>) newValue);
			return;
		case FootballMMPackage.LEAGUE__NUM_OF_LEGS:
			setNumOfLegs((Integer) newValue);
			return;
		case FootballMMPackage.LEAGUE__NUM_OF_RUNS:
			setNumOfRuns((Integer) newValue);
			return;
		case FootballMMPackage.LEAGUE__MATCH:
			getMatch().clear();
			getMatch().addAll((Collection<? extends Match>) newValue);
			return;
		case FootballMMPackage.LEAGUE__TABLE:
			getTable().clear();
			getTable().addAll((Collection<? extends TableEntry>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case FootballMMPackage.LEAGUE__NAME:
			setName(NAME_EDEFAULT);
			return;
		case FootballMMPackage.LEAGUE__TEAM:
			getTeam().clear();
			return;
		case FootballMMPackage.LEAGUE__NUM_OF_LEGS:
			setNumOfLegs(NUM_OF_LEGS_EDEFAULT);
			return;
		case FootballMMPackage.LEAGUE__NUM_OF_RUNS:
			setNumOfRuns(NUM_OF_RUNS_EDEFAULT);
			return;
		case FootballMMPackage.LEAGUE__MATCH:
			getMatch().clear();
			return;
		case FootballMMPackage.LEAGUE__TABLE:
			getTable().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case FootballMMPackage.LEAGUE__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case FootballMMPackage.LEAGUE__TEAM:
			return team != null && !team.isEmpty();
		case FootballMMPackage.LEAGUE__NUM_OF_LEGS:
			return numOfLegs != NUM_OF_LEGS_EDEFAULT;
		case FootballMMPackage.LEAGUE__NUM_OF_RUNS:
			return numOfRuns != NUM_OF_RUNS_EDEFAULT;
		case FootballMMPackage.LEAGUE__MATCH:
			return match != null && !match.isEmpty();
		case FootballMMPackage.LEAGUE__TABLE:
			return table != null && !table.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
		case FootballMMPackage.LEAGUE___POSITIVE_RUNS__DIAGNOSTICCHAIN_MAP:
			return positiveRuns((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case FootballMMPackage.LEAGUE___UNIQUE_TEAM_NAMES__DIAGNOSTICCHAIN_MAP:
			return uniqueTeamNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case FootballMMPackage.LEAGUE___EVEN_TEAMS__DIAGNOSTICCHAIN_MAP:
			return evenTeams((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case FootballMMPackage.LEAGUE___VALID_LEGS__DIAGNOSTICCHAIN_MAP:
			return validLegs((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", numOfLegs: ");
		result.append(numOfLegs);
		result.append(", numOfRuns: ");
		result.append(numOfRuns);
		result.append(')');
		return result.toString();
	}

} //LeagueImpl
