/**
 */
package se.lnu.football.footballMM;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Passing Style</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see se.lnu.football.footballMM.FootballMMPackage#getPassingStyle()
 * @model
 * @generated
 */
public enum PassingStyle implements Enumerator {
	/**
	 * The '<em><b>Longballs</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LONGBALLS_VALUE
	 * @generated
	 * @ordered
	 */
	LONGBALLS(0, "Longballs", "Longballs"),

	/**
	 * The '<em><b>One touch</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ONE_TOUCH_VALUE
	 * @generated
	 * @ordered
	 */
	ONE_TOUCH(1, "One_touch", "One_Touch"),

	/**
	 * The '<em><b>Target man</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TARGET_MAN_VALUE
	 * @generated
	 * @ordered
	 */
	TARGET_MAN(2, "Target_man", "Target_Man");

	/**
	 * The '<em><b>Longballs</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LONGBALLS
	 * @model name="Longballs"
	 * @generated
	 * @ordered
	 */
	public static final int LONGBALLS_VALUE = 0;

	/**
	 * The '<em><b>One touch</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ONE_TOUCH
	 * @model name="One_touch" literal="One_Touch"
	 * @generated
	 * @ordered
	 */
	public static final int ONE_TOUCH_VALUE = 1;

	/**
	 * The '<em><b>Target man</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TARGET_MAN
	 * @model name="Target_man" literal="Target_Man"
	 * @generated
	 * @ordered
	 */
	public static final int TARGET_MAN_VALUE = 2;

	/**
	 * An array of all the '<em><b>Passing Style</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final PassingStyle[] VALUES_ARRAY = new PassingStyle[] { LONGBALLS, ONE_TOUCH, TARGET_MAN, };

	/**
	 * A public read-only list of all the '<em><b>Passing Style</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<PassingStyle> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Passing Style</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PassingStyle get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			PassingStyle result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Passing Style</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PassingStyle getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			PassingStyle result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Passing Style</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PassingStyle get(int value) {
		switch (value) {
		case LONGBALLS_VALUE:
			return LONGBALLS;
		case ONE_TOUCH_VALUE:
			return ONE_TOUCH;
		case TARGET_MAN_VALUE:
			return TARGET_MAN;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private PassingStyle(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
		return value;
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
	public String getLiteral() {
		return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}

} //PassingStyle
