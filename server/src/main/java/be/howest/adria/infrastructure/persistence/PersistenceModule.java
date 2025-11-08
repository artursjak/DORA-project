package be.howest.adria.infrastructure.persistence;

import be.howest.adria.infrastructure.persistence.migrations.Migration;
import be.howest.adria.infrastructure.persistence.migrations.Seeder;
import be.howest.adria.infrastructure.persistence.repositories.SqliteBountyRepo;
import be.howest.adria.infrastructure.persistence.repositories.mappers.BountyMapper;
import be.howest.adria.infrastructure.persistence.repositories.SqliteItemRepo;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserRepo;
import be.howest.adria.infrastructure.persistence.repositories.SqliteFinancialRepo;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.shared.utils.Config;
import java.util.logging.Logger;
import java.util.logging.Level;

public class PersistenceModule {
  private static final Logger LOGGER = Logger.getLogger(PersistenceModule.class.getName());
  private static Config config;

  public static void init(Config cfg) {
    config = cfg;
    JdbcConnection.initialize(config.readSetting("sqlite.connectionString"));
    buildRepositories();
    migrateDatabase();
    seedDatabase();
  }

  private static void buildRepositories() {
    SqliteBountyRepo.initialize(JdbcConnection.instance(), new BountyMapper());
    SqliteItemRepo.initialize(JdbcConnection.instance());
    SqliteUserRepo.initialize(JdbcConnection.instance());
    SqliteFinancialRepo.initialize(JdbcConnection.instance());
  }

  private static void migrateDatabase() {
    migrateReadDatabase();
  }

  private static void migrateReadDatabase() {
    String migrationFilePath = config.readSetting("sqlite.migration.file");
    LOGGER.log(Level.INFO, "Migrating database with file {0}", migrationFilePath);
    Migration.migrate(migrationFilePath, JdbcConnection.instance());
  }

  private static void seedDatabase() {
    Seeder seeder = new Seeder(
            SqliteUserRepo.instance(),
            SqliteBountyRepo.instance(),
            SqliteItemRepo.instance());
    seeder.seed();
  }

  private PersistenceModule() {
    throw new IllegalStateException("Utility class");
  }
}
