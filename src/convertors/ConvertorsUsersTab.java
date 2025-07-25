/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package convertors;

/**
 *
 * @author mdi-3
 */
public class ConvertorsUsersTab {

	/*
	 * used to convert sql user-type to Java user-type To display in UI
	 */
	public static String utype_SqlToJava(String utype) {
		switch (utype) {
		case "rawmat":
			return "Raw Material Receiver";
		case "rawsend":
			return "Raw Material Manufacturer";
		case "manager":
			return "Manager";
		case "opdeptt":
			return "OPS Management";
		case "workstation":
			return "Workstation";
		case "dispatch":
			return "Dispatch";
		default:
			return utype;
		} // Dispatch, Manager, OPS Management, Raw Material Receiver, Workstation, Raw
			// Material Manufacturer
	}

	/*
	 * index to String converter for user type
	 * 
	 */
	public static String comboIndexToSqlString(int indx) {
		switch (indx) {
		case 0: // dispatch
			return "dispatch";

		case 1: // manager
			return "manager";

		case 2: // opdeppt
			return "opdeptt";

		case 3: // raw materials
			return "rawmat";

		case 4: // for production login
			return "workstation";
		case 5: //
			return "rawsend";
		default:
			return "unknown";
		}
	}
}