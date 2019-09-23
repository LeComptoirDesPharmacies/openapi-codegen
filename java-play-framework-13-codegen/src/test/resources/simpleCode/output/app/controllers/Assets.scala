package controllers.myModule

import controllers.Assets.Asset
import play.api.Play
import play.api.Play.current

/**
  * Permet de configurer les routes d'accès aux fichiers statiques
  */
object Assets extends controllers.AssetsBuilder {
  val ASSETS_PATH = Play.application.configuration.getString("assets.myModule.root.path")

  def public (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def img (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def js (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def css (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def doc (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
}