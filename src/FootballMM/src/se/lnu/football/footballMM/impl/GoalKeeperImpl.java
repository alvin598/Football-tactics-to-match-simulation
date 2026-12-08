/**
 */
package se.lnu.football.footballMM.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.FootballMMTables;
import se.lnu.football.footballMM.GoalKeeper;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Goal Keeper</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.GoalKeeperImpl#getGoalkeeping <em>Goalkeeping</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GoalKeeperImpl extends PlayerImpl implements GoalKeeper {
	/**
	 * The default value of the '{@link #getGoalkeeping() <em>Goalkeeping</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalkeeping()
	 * @generated
	 * @ordered
	 */
	protected static final int GOALKEEPING_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getGoalkeeping() <em>Goalkeeping</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalkeeping()
	 * @generated
	 * @ordered
	 */
	protected int goalkeeping = GOALKEEPING_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GoalKeeperImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.GOAL_KEEPER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getGoalkeeping() {
		return goalkeeping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGoalkeeping(int newGoalkeeping) {
		int oldGoalkeeping = goalkeeping;
		goalkeeping = newGoalkeeping;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.GOAL_KEEPER__GOALKEEPING,
					oldGoalkeeping, goalkeeping));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean goalkeepingInRange(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "GoalKeeper::goalkeepingInRange";
		try {
			/**
			 *
			 * inv goalkeepingInRange:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = goalkeeping >= 1 and goalkeeping <= 99
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.GOAL_KEEPER___GOALKEEPING_IN_RANGE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int goalkeeping_0 = this.getGoalkeeping();
				final /*@NonInvalid*/ IntegerValue BOXED_goalkeeping_0 = ValueUtil.integerValueOf(goalkeeping_0);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, BOXED_goalkeeping_0, FootballMMTables.INT_1).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
							.evaluate(executor, BOXED_goalkeeping_0, FootballMMTables.INT_99).booleanValue();
					if (!le_0) {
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case FootballMMPackage.GOAL_KEEPER__GOALKEEPING:
			return getGoalkeeping();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case FootballMMPackage.GOAL_KEEPER__GOALKEEPING:
			setGoalkeeping((Integer) newValue);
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
		case FootballMMPackage.GOAL_KEEPER__GOALKEEPING:
			setGoalkeeping(GOALKEEPING_EDEFAULT);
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
		case FootballMMPackage.GOAL_KEEPER__GOALKEEPING:
			return goalkeeping != GOALKEEPING_EDEFAULT;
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
		case FootballMMPackage.GOAL_KEEPER___GOALKEEPING_IN_RANGE__DIAGNOSTICCHAIN_MAP:
			return goalkeepingInRange((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (goalkeeping: ");
		result.append(goalkeeping);
		result.append(')');
		return result.toString();
	}

} //GoalKeeperImpl
