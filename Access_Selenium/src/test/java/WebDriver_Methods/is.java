//package WebDriver_Methods;
//Mouse actions using Actions
//Selenium's Actions class is used for advanced mouse and keyboard interactions.
//
//Import:
//
//import org.openqa.selenium.interactions.Actions;
//
//Create object:
//
//Actions actions = new Actions(driver);
//
//click()
//Performs a mouse click.
//
//actions.click(element).perform();
//
//You can also click at the current mouse location:
//
//actions.click().perform();
//
//doubleClick()
//Performs a double-click.
//
//actions.doubleClick(element).perform();
//
//Example:
//
//WebElement file = driver.findElement(By.id("file"));
//actions.doubleClick(file).perform();
//
//contextClick()
//Performs a right-click.
//
//actions.contextClick(element).perform();
//
//Example:
//
//WebElement menu = driver.findElement(By.id("menu"));
//actions.contextClick(menu).perform();
//
//moveToElement()
//Moves the mouse pointer over an element.
//
//actions.moveToElement(element).perform();
//
//Useful for hover menus.
//
//Example:
//
//WebElement products = driver.findElement(By.id("products"));
//
//actions.moveToElement(products).perform();
//
//clickAndHold()
//Presses and holds the mouse button.
//
//actions.clickAndHold(element).perform();
//
//release()
//Releases the mouse button.
//
//actions.release().perform();
//
//Often used with drag-and-drop operations.
//
//dragAndDrop()
//Drags an element and drops it onto another element.
//
//Syntax:
//
//actions.dragAndDrop(source, target).perform();
//
//Example:
//
//WebElement source = driver.findElement(By.id("source"));
//WebElement target = driver.findElement(By.id("target"));
//
//actions.dragAndDrop(source, target).perform();
//
//dragAndDropBy()
//Drags an element by a specified number of pixels.
//
//Syntax:
//
//actions.dragAndDropBy(element, xOffset, yOffset).perform();
//
//Example:
//
//actions.dragAndDropBy(slider, 100, 0).perform();
//
//This moves the slider 100 pixels horizontally.