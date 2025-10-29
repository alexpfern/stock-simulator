package controller;

public class MockDatedControllerImpl implements Controller {
  StringBuilder log;

  public MockDatedControllerImpl() {
    log = new StringBuilder();
  }

  @Override
  public void run() {
    log.append("Ran");
  }

  public String returnLog() {
    return this.log.toString();
  }
}
