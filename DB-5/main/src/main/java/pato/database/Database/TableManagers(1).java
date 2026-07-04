package pato.database.Database;

import pato.database.ModelManagers.*;

public class TableManagers {

    private RolesManager rolesManager;
    private TeachersManager teachersManager;
    private ChairsManager chairsManager;
    private GroupsManager groupsManager;
    private SpecializationsManager specializationsManager;
    private UsersManager usersManager;
    private PhonesManager phonesManager;
    private AppointmentsManager appointmentsManager;

    public TableManagers() {
        this.rolesManager = new RolesManager();
        this.teachersManager = new TeachersManager();
        this.chairsManager = new ChairsManager();
        this.groupsManager = new GroupsManager();
        this.specializationsManager = new SpecializationsManager();
        this.usersManager = new UsersManager();
        this.phonesManager = new PhonesManager();
        this.appointmentsManager = new AppointmentsManager();
    }

    public RolesManager getRolesManager() {
        return rolesManager;
    }

    public TeachersManager getTeachersManager() {
        return teachersManager;
    }

    public ChairsManager getChairsManager() {
        return chairsManager;
    }

    public GroupsManager getGroupsManager() {
        return groupsManager;
    }

    public SpecializationsManager getSpecializationsManager() {
        return specializationsManager;
    }

    public UsersManager getUsersManager() {
        return usersManager;
    }

    public PhonesManager getPhonesManager() {
        return phonesManager;
    }

    public AppointmentsManager getAppointmentsManager() {
        return appointmentsManager;
    }
}
