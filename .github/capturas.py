"""Captura o relatório HTML original produzido pelo Postman CLI."""
from pathlib import Path
from shutil import which
from playwright.sync_api import sync_playwright

destino = Path("capturas")
destino.mkdir(exist_ok=True)
with sync_playwright() as engine:
    browser = engine.chromium.launch(executable_path=which("google-chrome"))
    page = browser.new_page(viewport={"width": 1080, "height": 840})
    page.goto(Path("resultado.html").resolve().as_uri())
    page.screenshot(path=destino / "00.jpg", type="jpeg", quality=80)
    page.get_by_text("All Requests", exact=True).click()
    nomes = page.locator(".execution-name").all_text_contents()
    assert len(nomes) == 12
    for indice, nome in enumerate(nomes, 1):
        titulo = page.locator(".execution-name").filter(has_text=nome.strip())
        painel = titulo.locator("xpath=ancestor::div[contains(concat(' ',normalize-space(@class),' '),' dynamic-accordion ')][1]")
        titulo.click()
        for rotulo in ["Request body", "Response body"]:
            botao = painel.get_by_text(rotulo, exact=True)
            if botao.count():
                botao.first.click()
        painel.screenshot(path=destino / f"{indice:02}.jpg", type="jpeg", quality=80)
        titulo.click()
    browser.close()
