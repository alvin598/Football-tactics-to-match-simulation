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
import org.eclipse.ocl.pivot.values.InvalidValueException;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.FootballMMTables;
import se.lnu.football.footballMM.OutfieldPlayer;
import se.lnu.football.footballMM.Position;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Outfield Player</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.OutfieldPlayerImpl#getShooting <em>Shooting</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.OutfieldPlayerImpl#getDefending <em>Defending</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.OutfieldPlayerImpl#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @generated
 */
public class OutfieldPlayerImpl extends PlayerImpl implements OutfieldPlayer {
	/**
	 * The default value of the '{@link #getShooting() <em>Shooting</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShooting()
	 * @generated
	 * @ordered
	 */
	protected static final int SHOOTING_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getShooting() <em>Shooting</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShooting()
	 * @generated
	 * @ordered
	 */
	protected int shooting = SHOOTING_EDEFAULT;

	/**
	 * The default value of the '{@link #getDefending() <em>Defending</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefending()
	 * @generated
	 * @ordered
	 */
	protected static final int DEFENDING_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDefending() <em>Defending</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefending()
	 * @generated
	 * @ordered
	 */
	protected int defending = DEFENDING_EDEFAULT;

	/**
	 * The default value of the '{@link #getPosition() <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosition()
	 * @generated
	 * @ordered
	 */
	protected static final Position POSITION_EDEFAULT = Position.DEFENDER;

	/**
	 * The cached value of the '{@link #getPosition() <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosition()
	 * @generated
	 * @ordered
	 */
	protected Position position = POSITION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected OutfieldPlayerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.OUTFIELD_PLAYER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getShooting() {
		return shooting;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setShooting(int newShooting) {
		int oldShooting = shooting;
		shooting = newShooting;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.OUTFIELD_PLAYER__SHOOTING,
					oldShooting, shooting));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDefending() {
		return defending;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDefending(int newDefending) {
		int oldDefending = defending;
		defending = newDefending;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.OUTFIELD_PLAYER__DEFENDING,
					oldDefending, defending));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Position getPosition() {
		return position;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPosition(Position newPosition) {
		Position oldPosition = position;
		position = newPosition == null ? POSITION_EDEFAULT : newPosition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.OUTFIELD_PLAYER__POSITION,
					oldPosition, position));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ratingsInRange(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "OutfieldPlayer::ratingsInRange";
		try {
			/**
			 *
			 * inv ratingsInRange:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = shooting >= 1 and shooting <= 99 and defending >= 1 and defending <= 99
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					FootballMMPackage.Literals.OUTFIELD_PLAYER___RATINGS_IN_RANGE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, FootballMMTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ int defending_0 = this.getDefending();
					final /*@NonInvalid*/ IntegerValue BOXED_defending_0 = ValueUtil.integerValueOf(defending_0);
					/*@Caught*/ Object CAUGHT_and_0;
					try {
						final /*@NonInvalid*/ int shooting_0 = this.getShooting();
						final /*@NonInvalid*/ IntegerValue BOXED_shooting_0 = ValueUtil.integerValueOf(shooting_0);
						final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
								.evaluate(executor, BOXED_shooting_0, FootballMMTables.INT_1).booleanValue();
						final /*@NonInvalid*/ Boolean and;
						if (!ge) {
							and = ValueUtil.FALSE_VALUE;
						} else {
							final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
									.evaluate(executor, BOXED_shooting_0, FootballMMTables.INT_99).booleanValue();
							if (!le_0) {
								and = ValueUtil.FALSE_VALUE;
							} else {
								and = ValueUtil.TRUE_VALUE;
							}
						}
						final /*@Thrown*/ Boolean and_0;
						if (and == ValueUtil.FALSE_VALUE) {
							and_0 = ValueUtil.FALSE_VALUE;
						} else {
							final /*@NonInvalid*/ boolean ge_0 = OclComparableGreaterThanEqualOperation.INSTANCE
									.evaluate(executor, BOXED_defending_0, FootballMMTables.INT_1).booleanValue();
							if (!ge_0) {
								and_0 = ValueUtil.FALSE_VALUE;
							} else {
								if (and == null) {
									and_0 = null;
								} else {
									and_0 = ValueUtil.TRUE_VALUE;
								}
							}
						}
						CAUGHT_and_0 = and_0;
					} catch (Exception e) {
						CAUGHT_and_0 = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_and_0 == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean le_1 = OclComparableLessThanEqualOperation.INSTANCE
								.evaluate(executor, BOXED_defending_0, FootballMMTables.INT_99).booleanValue();
						if (!le_1) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_and_0 instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_and_0;
							}
							if (CAUGHT_and_0 == null) {
								result = null;
							} else {
								result = ValueUtil.TRUE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, FootballMMTables.INT_0)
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
		case FootballMMPackage.OUTFIELD_PLAYER__SHOOTING:
			return getShooting();
		case FootballMMPackage.OUTFIELD_PLAYER__DEFENDING:
			return getDefending();
		case FootballMMPackage.OUTFIELD_PLAYER__POSITION:
			return getPosition();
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
		case FootballMMPackage.OUTFIELD_PLAYER__SHOOTING:
			setShooting((Integer) newValue);
			return;
		case FootballMMPackage.OUTFIELD_PLAYER__DEFENDING:
			setDefending((Integer) newValue);
			return;
		case FootballMMPackage.OUTFIELD_PLAYER__POSITION:
			setPosition((Position) newValue);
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
		case FootballMMPackage.OUTFIELD_PLAYER__SHOOTING:
			setShooting(SHOOTING_EDEFAULT);
			return;
		case FootballMMPackage.OUTFIELD_PLAYER__DEFENDING:
			setDefending(DEFENDING_EDEFAULT);
			return;
		case FootballMMPackage.OUTFIELD_PLAYER__POSITION:
			setPosition(POSITION_EDEFAULT);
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
		case FootballMMPackage.OUTFIELD_PLAYER__SHOOTING:
			return shooting != SHOOTING_EDEFAULT;
		case FootballMMPackage.OUTFIELD_PLAYER__DEFENDING:
			return defending != DEFENDING_EDEFAULT;
		case FootballMMPackage.OUTFIELD_PLAYER__POSITION:
			return position != POSITION_EDEFAULT;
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
		case FootballMMPackage.OUTFIELD_PLAYER___RATINGS_IN_RANGE__DIAGNOSTICCHAIN_MAP:
			return ratingsInRange((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (shooting: ");
		result.append(shooting);
		result.append(", defending: ");
		result.append(defending);
		result.append(", position: ");
		result.append(position);
		result.append(')');
		return result.toString();
	}

} //OutfieldPlayerImpl
